package com.karthik.newsportal.core.workflow;

import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.ParticipantStepChooser;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.apache.commons.lang3.StringUtils;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.karthik.newsportal.core.osgiservice.AppConstants2.ADMINISTRATORS;
import static com.karthik.newsportal.core.osgiservice.AppConstants2.CONTENT_AUTHORS;

@Component(
        service = ParticipantStepChooser.class,
        property = {
                "chooser.label=My Participant Chooser"  
        }
)
public class ApprovePageContentStep implements ParticipantStepChooser {

    private static final String TAG = ApproveAssetMetadataStep.class.getSimpleName();
    private static final Logger LOGGER = LoggerFactory.getLogger(ApproveAssetMetadataStep.class);

    private static final String CONTENT_PATH = "/content/newsportal";

    protected static final String CHOOSER_LABEL_VALUE = "Approve Asset Metadata";

    @Override
    public String getParticipant(WorkItem workItem, WorkflowSession workflowSession, MetaDataMap metaDataMap) {
        // Getting payload from Workflow - workItem -> workflowData -> payload
        String payloadType = workItem.getWorkflowData().getPayloadType();
        LOGGER.debug("{}: Payload type: {}", TAG, payloadType);
        // Check type of payload; there are two - JCR_PATH and JCR_UUID
        if (StringUtils.equals(payloadType, "JCR_PATH")) {
            // Get the JCR path from the payload
            String path = workItem.getWorkflowData().getPayload().toString();
            LOGGER.debug("{}: Payload path: {}", TAG, path);
            // Get process arguments which will contain the properties to update
            if (path.startsWith(CONTENT_PATH)) {
                LOGGER.debug("{}: selected user/group: {}", TAG, CONTENT_AUTHORS);
                return CONTENT_AUTHORS;
            }
        }
        return ADMINISTRATORS;
    }
}