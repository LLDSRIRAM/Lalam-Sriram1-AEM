package com.karthik.newsportal.core.listeners;

import com.day.cq.replication.ReplicationAction;
import com.day.cq.replication.ReplicationActionType;
import org.apache.sling.api.resource.LoginException;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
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
public class PageActivationEvenHandler implements EventHandler {

    private static final Logger LOG = LoggerFactory.getLogger(PageActivationEvenHandler.class);
    private static final String SERVICE_USER = "sriram";

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void handleEvent(Event event) {
        ReplicationAction action = ReplicationAction.fromEvent(event);

        // Fixed: Use .equals() instead of EQUALS operator
        if (action != null && ReplicationActionType.ACTIVATE.equals(action.getType())) {
            String path = action.getPath();
            LOG.info("PageActivationEvenHandler: Page activated/published at path: {}", path);

            // Fixed: Safely obtain ResourceResolver using ResourceResolverFactory
            Map<String, Object> param = Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, SERVICE_USER);
            try (ResourceResolver resourceResolver = resolverFactory.getServiceResourceResolver(param)) {
                if (resourceResolver != null) {
                    LOG.info("PageActivationEvenHandler: ResourceResolver obtained successfully for path: {}", path);
                }
            } catch (LoginException e) {
                LOG.error("PageActivationEvenHandler: LoginException occurred: {}", e.getMessage());
            }
        }
    }
}
