package com.karthik.newsportal.core.listeners;

import com.day.cq.replication.ReplicationAction;
import com.day.cq.replication.ReplicationActionType;
import org.apache.sling.api.resource.*;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventConstants;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.Map;

@Component(service = EventHandler.class,
           immediate = true,
           property = {
                   EventConstants.EVENT_TOPIC + "=" + ReplicationAction.EVENT_TOPIC
           })
public class PagePublishPropertyHandler implements EventHandler {

    private static final Logger LOG = LoggerFactory.getLogger(PagePublishPropertyHandler.class);
    private static final String SERVICE_USER = "sriram";

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void handleEvent(Event event) {
        ReplicationAction action = ReplicationAction.fromEvent(event);

        if (action != null && ReplicationActionType.ACTIVATE.equals(action.getType())) {
            String pagePath = action.getPath();
            LOG.info("Event Triggered: Page published at {}", pagePath);

            updatePageProperty(pagePath);
        }
    }

    private void updatePageProperty(String path) {
        Map<String, Object> param = Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, SERVICE_USER);
        
        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(param)) {
            // Target the jcr:content node of the published page
            Resource resource = resolver.getResource(path + "/jcr:content");
            
            if (resource != null) {
                ModifiableValueMap properties = resource.adaptTo(ModifiableValueMap.class);
                if (properties != null) {
                    properties.put("changed", true);
                    resolver.commit();
                    LOG.info("Property 'changed=true' added to {}", path);
                }
            }
        } catch (LoginException | PersistenceException e) {
            LOG.error("Error updating property for path {}: {}", path, e.getMessage());
        }
    }
}