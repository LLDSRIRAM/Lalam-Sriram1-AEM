package com.karthik.newsportal.core.services;

// package com.karthik.newsportal.core.services.impl;

import com.adobe.cq.dam.cfm.ContentFragment;
import com.adobe.cq.dam.cfm.ContentFragmentException;
import com.adobe.cq.dam.cfm.ContentFragmentManager;
import com.adobe.cq.dam.cfm.FragmentTemplate;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

@Component(immediate = true)
public class EmployeeCFInitializer {

    private static final Logger LOG = LoggerFactory.getLogger(EmployeeCFInitializer.class);

    // Target folder path requested
    private static final String TARGET_CF_FOLDER = "/content/dam/ramu/cf";
    
    // Path to your Employee Content Fragment Model (Update this path to match your model)
    private static final String MODEL_PATH = "/conf/newsportal/settings/dam/cfm/models/employee-data";

    private static final String[][] EMPLOYEES = null;

    @Reference
    private ResourceResolverFactory resolverFactory;

    // Hardcoded dataset from CSV
    // private static final String[][] EMPLOYEES = {
    //     {"EMP4821", "Aarav Sharma", "aarav.sharma@example.com", "9876543210", "Bengaluru"},
    //     {"EMP7315", "Priya Nair", "priya.nair@example.com", "9123456781", "Hyderabad"},
    //     {"EMP1958", "Rohan Verma", "rohan.verma@example.com", "9988776655", "Pune"},
    //     {"EMP8642", "Neha Gupta", "neha.gupta@example.com", "9012345678", "Chennai"},
    //     {"EMP5279", "Vikram Singh", "vikram.singh@example.com", "9765432109", "Mumbai"},
    //     {"EMP3486", "Ananya Rao", "ananya.rao@example.com", "9345678901", "Delhi"},
    //     {"EMP9104", "Karan Mehta", "karan.mehta@example.com", "9456781230", "Kolkata"},
    //     {"EMP2763", "Sneha Iyer", "sneha.iyer@example.com", "9567890123", "Kochi"},
    //     {"EMP6437", "Aditya Joshi", "aditya.joshi@example.com", "9678901234", "Ahmedabad"},
    //     {"EMP1589", "Meera Patel", "meera.patel@example.com", "9789012345", "Jaipur"}
    // };

    @Activate
    protected void activate() {
        LOG.info("Initializing Employee Content Fragments under {}", TARGET_CF_FOLDER);

        Map<String, Object> param = new HashMap<>();
        param.put(ResourceResolverFactory.SUBSERVICE, "sriram");

        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(param)) {

            Resource parentFolder = resolver.getResource(TARGET_CF_FOLDER);
            if (parentFolder == null) {
                LOG.error("Target folder {} does not exist. Please create it first.", TARGET_CF_FOLDER);
                return;
            }

            Resource templateResource = resolver.getResource(MODEL_PATH);
            if (templateResource == null) {
                LOG.error("Content Fragment Model not found at {}", MODEL_PATH);
                return;
            }

            FragmentTemplate template = templateResource.adaptTo(FragmentTemplate.class);
            if (template == null) {
                LOG.error("Failed to adapt model resource to FragmentTemplate");
                return;
            }

            int createdCount = 0;

            for (String[] emp : EMPLOYEES) {
                String empId = emp[0];
                String empName = emp[1];
                String email = emp[2];
                String phoneNumber = emp[3];
                String location = emp[4];

                // Node-friendly name: e.g., emp4821-aarav-sharma
                String nodeName = (empId + "-" + empName).toLowerCase().replaceAll("[^a-z0-9]", "-");
                String targetPath = TARGET_CF_FOLDER + "/" + nodeName;

                // Idempotency check: Skip if CF already exists
                if (resolver.getResource(targetPath) != null) {
                    LOG.info("Content Fragment already exists at {}, skipping...", targetPath);
                    continue;
                }

                // Create Content Fragment
                ContentFragment fragment = template.createFragment(parentFolder, nodeName, empName);

                // Set Element Values
                setElementContent(fragment, "empId", empId);
                setElementContent(fragment, "empName", empName);
                setElementContent(fragment, "email", email);
                setElementContent(fragment, "phoneNumber", phoneNumber);
                setElementContent(fragment, "location", location);

                createdCount++;
            }

            if (createdCount > 0) {
                resolver.commit();
                LOG.info("Successfully created {} new Employee Content Fragments under {}", createdCount, TARGET_CF_FOLDER);
            } else {
                LOG.info("No new Content Fragments created (all already existed).");
            }

        } catch (Exception e) {
            LOG.error("Error creating Content Fragments on bundle activation", e);
        }
    }

    private void setElementContent(ContentFragment fragment, String elementId, String value) throws ContentFragmentException {
        if (fragment.hasElement(elementId)) {
            fragment.getElement(elementId).setContent(value, "text/plain");
        } else {
            LOG.warn("Element {} not found in Content Fragment Model", elementId);
        }
    }
}