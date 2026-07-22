package com.karthik.newsportal.core.schedulers;

import com.day.cq.replication.ReplicationActionType;
import com.day.cq.replication.Replicator;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.apache.sling.discovery.TopologyEvent;
import org.apache.sling.discovery.TopologyEventListener;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.Designate;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Session;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

@Designate(ocd = AutoPublishScheduler.Config.class)
@Component(service = {Runnable.class, TopologyEventListener.class}, immediate = true)
public class AutoPublishScheduler implements Runnable, TopologyEventListener {

    @ObjectClassDefinition(name = "NewsPortal Auto-Publish Child Pages Scheduler")
    public @interface Config {
        @AttributeDefinition(name = "Cron Expression", description = "Expression to trigger the job")
        String scheduler_expression() default "0 0/3 * 1/1 * ? *";

        @AttributeDefinition(name = "Parent Path", description = "The path whose child pages will be published")
        String parent_path() default "/content/newsportal";

        @AttributeDefinition(name = "Concurrent", description = "Allow concurrent execution")
        boolean scheduler_concurrent() default false;
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private boolean isLeader = false;
    private String parentPath;

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Reference
    private Replicator replicator;

    @Override
    public void handleTopologyEvent(TopologyEvent event) {
        // Essential for AEMaaCS: ensures logic only runs on one node
        this.isLeader = event.getNewView().getLocalInstance().isLeader();
    }

    protected void activate(Config config) {
        this.parentPath = config.parent_path();
    }

    @Override
    public void run() {
        if (!isLeader) {
            return;
        }

        Map<String, Object> param = Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, "sriram");
        
        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(param)) {
            Session session = resolver.adaptTo(Session.class);
            Resource parentResource = resolver.getResource(parentPath);

            if (parentResource != null) {
                logger.info("Auto-Publish Scheduler starting for path: {}", parentPath);
                
                // Iterate through child resources
                Iterator<Resource> children = parentResource.listChildren();
                while (children.hasNext()) {
                    Resource child = children.next();
                    
                    // Filter for cq:Page nodes only
                    if ("cq:Page".equals(child.getResourceType()) || child.adaptTo(com.day.cq.wcm.api.Page.class) != null) {
                        String pagePath = child.getPath();
                        
                        // Execute Publication
                        replicator.replicate(session, ReplicationActionType.ACTIVATE, pagePath);
                        logger.info("Automatically Published child page: {}", pagePath);
                    }
                }
            } else {
                logger.warn("Specified parent path {} does not exist.", parentPath);
            }
        } catch (Exception e) {
            logger.error("Error during Auto-Publish execution: {}", e.getMessage());
        }
    }
}