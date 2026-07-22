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
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

@Designate(ocd = ExpiryScheduler.Config.class)
@Component(service = {Runnable.class, TopologyEventListener.class}, immediate = true)
public class ExpiryScheduler implements Runnable, TopologyEventListener {

    @ObjectClassDefinition(name = "NewsPortal Expiry Scheduler")
    public @interface Config {
        @AttributeDefinition(name = "Cron Expression")
        String scheduler_expression() default "0 0/3 * 1/1 * ? *";

        @AttributeDefinition(name = "Concurrent")
        boolean scheduler_concurrent() default false;
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private boolean isLeader = false;

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Reference
    private Replicator replicator;

    // Updated to match your mapping
    private static final String SUB_SERVICE = "sriram";

    @Override
    public void handleTopologyEvent(TopologyEvent event) {
        this.isLeader = event.getNewView().getLocalInstance().isLeader();
    }

    @Override
    public void run() {
        // Cloud instances: Only execute on the leader to prevent duplicate replication calls
        if (!isLeader) {
            return;
        }

        Map<String, Object> param = Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, SUB_SERVICE);
        
        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(param)) {
            Calendar now = Calendar.getInstance();
            now.set(Calendar.SECOND, 0);
            now.set(Calendar.MILLISECOND, 0);

            // Query pages under your project path with the expiryDate property
            String query = "SELECT * FROM [cq:PageContent] AS s WHERE ISDESCENDANTNODE(s, '/content/newsportal') " +
                           "AND s.[expiryDate] IS NOT NULL";
            
            Iterator<Resource> results = resolver.findResources(query, "JCR-SQL2");

            while (results.hasNext()) {
                Resource jcrContent = results.next();
                Calendar expiryDate = jcrContent.getValueMap().get("expiryDate", Calendar.class);
                
                // Get the page path (parent of jcr:content)
                Resource pageResource = jcrContent.getParent();
                if (pageResource == null) continue;
                String pagePath = pageResource.getPath();

                if (expiryDate != null) {
                    handleReplication(resolver, expiryDate, now, pagePath);
                }
            }
        } catch (Exception e) {
            logger.error("Error executing ExpiryScheduler with service user mapping 'sriram': {}", e.getMessage());
        }
    }

    private void handleReplication(ResourceResolver resolver, Calendar expiry, Calendar now, String path) {
        try {
            Session session = resolver.adaptTo(Session.class);
            
            if (isSameMinute(expiry, now)) {
                replicator.replicate(session, ReplicationActionType.ACTIVATE, path);
                logger.info("Scheduler [ACTIVATE]: {}", path);
            } else if (expiry.before(now)) {
                replicator.replicate(session, ReplicationActionType.DEACTIVATE, path);
                logger.info("Scheduler [DEACTIVATE]: {}", path);
            }
        } catch (Exception e) {
            logger.error("Replication failed for {}: {}", path, e.getMessage());
        }
    }

    private boolean isSameMinute(Calendar c1, Calendar c2) {
        return c1.get(Calendar.YEAR) == c2.get(Calendar.YEAR) &&
               c1.get(Calendar.DAY_OF_YEAR) == c2.get(Calendar.DAY_OF_YEAR) &&
               c1.get(Calendar.HOUR_OF_DAY) == c2.get(Calendar.HOUR_OF_DAY) &&
               c1.get(Calendar.MINUTE) == c2.get(Calendar.MINUTE);
    }
}