package com.karthik.newsportal.core.workflow;

// package com.newsportal.core.workflow;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Node;
import javax.jcr.Session;
import java.util.Calendar;

@Component(property = {"process.label=Set Expiry Date Process"})
public class SetExpiryDateProcess implements WorkflowProcess {

    private static final Logger LOG = LoggerFactory.getLogger(SetExpiryDateProcess.class);

    @Override
    public void execute(WorkItem workItem, WorkflowSession workflowSession, MetaDataMap metaDataMap) {
        try {
            String path = workItem.getWorkflowData().getPayload().toString();
            Session session = workflowSession.adaptTo(Session.class);

            if (session.nodeExists(path)) {
                Node contentNode = session.getNode(path);
                contentNode.setProperty("expiryDate", Calendar.getInstance());
                session.save();
                LOG.info("Set expiryDate on node: {}", path);
            }
        } catch (Exception e) {
            LOG.error("Failed to set expiryDate", e);
        }
    }
}

