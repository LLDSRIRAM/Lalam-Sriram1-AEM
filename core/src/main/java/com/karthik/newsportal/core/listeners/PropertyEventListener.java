package com.karthik.newsportal.core.listeners;

import org.apache.sling.api.resource.LoginException;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.RepositoryException;
import javax.jcr.Session;
import javax.jcr.observation.Event;
import javax.jcr.observation.EventIterator;
import javax.jcr.observation.EventListener;
import java.util.Collections;
import java.util.Map;

@Component(service = EventListener.class, immediate = true)
public class PropertyEventListener implements EventListener {

    private static final String TAG = PropertyEventListener.class.getSimpleName();
    private static final Logger LOGGER = LoggerFactory.getLogger(PropertyEventListener.class);
    private static final String SERVICE_USER = "sriram";

    @Reference
    private ResourceResolverFactory resolverFactory;

    private ResourceResolver resourceResolver;
    private Session session;

    @Activate
    protected void activate() {
        try {
            Map<String, Object> param = Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, SERVICE_USER);
            resourceResolver = resolverFactory.getServiceResourceResolver(param);

            if (resourceResolver != null) {
                // Adapting the Resource Resolver to Session
                session = resourceResolver.adaptTo(Session.class);
                // Adding the event listener
                if (session != null) {
                    session.getWorkspace().getObservationManager().addEventListener(
                            this, Event.PROPERTY_ADDED,
                            "/content/newsportal/us/en", true, null,
                            null, false);
                    LOGGER.info("{}: Event listener registered successfully on /content/newsportal/us/en", TAG);
                }
            }
        } catch (LoginException | RepositoryException e) {
            LOGGER.error("{}: exception occurred during activation: {}", TAG, e.getMessage());
        }
    }

    @Deactivate
    protected void deactivate() {
        try {
            if (session != null) {
                session.getWorkspace().getObservationManager().removeEventListener(this);
                LOGGER.info("{}: Event listener unregistered successfully", TAG);
            }
        } catch (RepositoryException e) {
            LOGGER.error("{}: exception occurred during deactivation: {}", TAG, e.getMessage());
        } finally {
            if (resourceResolver != null && resourceResolver.isLive()) {
                resourceResolver.close();
            }
        }
    }

    @Override
    public void onEvent(EventIterator events) {
        try {
            // Loop through all the events
            while (events.hasNext()) {
                // Get the current event
                Event event = events.nextEvent();
                LOGGER.info("{}: Event was added by: {} at path: {}", TAG, event.getUserID(), event.getPath());
            }
        } catch (RepositoryException e) {
            LOGGER.error("{}: exception occurred: {}", TAG, e.getMessage());
        }
    }
}
