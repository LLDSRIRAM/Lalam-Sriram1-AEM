package com.karthik.newsportal.core.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = WorkflowProcess.class, property = {"process.label=Newsportal Publish Notification Process"})
public class PublishNotificationProcess implements WorkflowProcess {

    private static final Logger LOG = LoggerFactory.getLogger(PublishNotificationProcess.class);

    @Override
    public void execute(WorkItem workItem, WorkflowSession workflowSession, MetaDataMap metaDataMap) throws WorkflowException {
        String payload = workItem.getWorkflowData().getPayload().toString();
        LOG.info("WORKFLOW_LOG: Processing publication for payload: {}", payload);
        
        // Logic for sending email would go here using MessageGatewayService
    }
}