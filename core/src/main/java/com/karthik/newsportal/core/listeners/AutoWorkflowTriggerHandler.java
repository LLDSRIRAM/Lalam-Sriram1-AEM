package com.karthik.newsportal.core.listeners;

import com.day.cq.replication.ReplicationAction;
import com.day.cq.replication.ReplicationActionType;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.model.WorkflowModel;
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
           property = { EventConstants.EVENT_TOPIC + "=" + ReplicationAction.EVENT_TOPIC })
public class AutoWorkflowTriggerHandler implements EventHandler {

    private static final Logger LOG = LoggerFactory.getLogger(AutoWorkflowTriggerHandler.class);
    private static final String SERVICE_USER = "sriram"; // Using your existing working service user
    private static final String MODEL_PATH = "/var/workflow/models/newsportal_publish_workflow";

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void handleEvent(Event event) {
        ReplicationAction action = ReplicationAction.fromEvent(event);
        if (action != null && ReplicationActionType.ACTIVATE.equals(action.getType())) {
            String path = action.getPath();
            LOG.info("Event Caught: Starting workflow for {}", path);
            startWorkflow(path);
        }
    }

    private void startWorkflow(String payloadPath) {
        Map<String, Object> auth = Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, SERVICE_USER);
        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(auth)) {
            WorkflowSession wfSession = resolver.adaptTo(WorkflowSession.class);
            if (wfSession != null) {
                WorkflowModel model = wfSession.getModel(MODEL_PATH);
                wfSession.startWorkflow(model, wfSession.newWorkflowData("JCR_PATH", payloadPath));
                LOG.info("SUCCESS: Workflow started for {}", payloadPath);
            }
        } catch (Exception e) {
            LOG.error("FAIL: Could not start workflow", e);
        }
    }
}