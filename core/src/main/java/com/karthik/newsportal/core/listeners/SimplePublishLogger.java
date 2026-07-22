
package com.karthik.newsportal.core.listeners;

import com.day.cq.replication.ReplicationAction;
import com.day.cq.replication.ReplicationActionType;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.event.Event;
import org.osgi.service.event.EventConstants;
import org.osgi.service.event.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = EventHandler.class,
           immediate = true,
           property = {
                   // Listen to the general replication topic
                   EventConstants.EVENT_TOPIC + "=" + ReplicationAction.EVENT_TOPIC
           })
public class SimplePublishLogger implements EventHandler {

    private static final Logger LOG = LoggerFactory.getLogger(SimplePublishLogger.class);

    @Override
    public void handleEvent(Event event) {
        ReplicationAction action = ReplicationAction.fromEvent(event);
        
        // We only care about successful activations (Publish)
        if (action != null && ReplicationActionType.ACTIVATE.equals(action.getType())) {
            String path = action.getPath();
            // This will show up in your Cloud Manager or local logs
            LOG.info("NEWS_PORTAL_LOG: Page published at -> {}", path);
        }
    }
}