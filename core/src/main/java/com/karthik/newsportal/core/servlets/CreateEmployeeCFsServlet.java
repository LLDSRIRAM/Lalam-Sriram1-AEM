package com.karthik.newsportal.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceUtil;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Node;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

@Component(service = Servlet.class)
@SlingServletPaths("/bin/newsportal/generate-employees")
public class CreateEmployeeCFsServlet extends SlingAllMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(CreateEmployeeCFsServlet.class);

    private static final String FILE_PATH = "/content/dam/newsportal/emp.txt";
    private static final String TARGET_CF_FOLDER = "/content/dam/ramu/cfm";
    private static final String MODEL_PATH = "/conf/newsportal/settings/dam/cfm/models/employee-data";

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response) 
            throws ServletException, IOException {

        response.setContentType("text/plain");
        PrintWriter writer = response.getWriter();
        writer.println("=== STARTING PROCESS: GENERATING EMPLOYEE CONTENT FRAGMENTS ===");

        ResourceResolver resolver = request.getResourceResolver();

        try {
            String originalBinaryPath = FILE_PATH + "/jcr:content/renditions/original/jcr:content";
            Resource binaryResource = resolver.getResource(originalBinaryPath);
            if (binaryResource == null) {
                binaryResource = resolver.getResource(FILE_PATH + "/jcr:content");
            }

            if (binaryResource == null) {
                writer.println("ERROR: File binary resource not found at: " + FILE_PATH);
                return;
            }

            InputStream inputStream = binaryResource.adaptTo(InputStream.class);
            if (inputStream == null) {
                writer.println("ERROR: Could not adapt file to InputStream at: " + FILE_PATH);
                return;
            }

            Resource parentFolder = resolver.getResource(TARGET_CF_FOLDER);
            if (parentFolder == null) {
                parentFolder = ResourceUtil.getOrCreateResource(
                        resolver,
                        TARGET_CF_FOLDER,
                        Collections.singletonMap("jcr:primaryType", "sling:Folder"),
                        "nt:unstructured",
                        true
                );
            }

            Node parentNode = parentFolder.adaptTo(Node.class);

            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            String line;
            boolean isHeader = true;
            int count = 0;

            while ((line = reader.readLine()) != null) {
                if (line == null || line.trim().isEmpty()) continue;

                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] fields = line.split(",");
                if (fields.length < 5) continue;

                String empId = fields[0].trim();
                String empName = fields[1].trim();
                String email = fields[2].trim();
                String phoneNumber = fields[3].trim();
                String location = fields[4].trim();

               String nodeName = (empId + "-" + empName).toLowerCase().replaceAll("[^a-z0-9]", "-");
            String cfPath = TARGET_CF_FOLDER + "/" + nodeName;
            
            Resource existingCf = resolver.getResource(cfPath);
            Node cfNode;
            
            if (existingCf != null) {
                // 1. Get existing node for update
                cfNode = existingCf.adaptTo(Node.class);
                writer.println("Updating existing Content Fragment: " + nodeName);
            } else {
                // 2. Create new dam:Asset Node if it doesn't exist
                cfNode = parentNode.addNode(nodeName, "dam:Asset");
                writer.println("Creating new Content Fragment: " + nodeName);
            }
            
            // Ensure jcr:content exists
            Node jcrContent = cfNode.hasNode("jcr:content") ? cfNode.getNode("jcr:content") : cfNode.addNode("jcr:content", "dam:AssetContent");
            jcrContent.setProperty("contentFragment", true);
            jcrContent.setProperty("jcr:title", empName);
            
            if (!jcrContent.hasNode("renditions")) {
                jcrContent.addNode("renditions", "nt:folder");
            }
            
            Node metadata = jcrContent.hasNode("metadata") ? jcrContent.getNode("metadata") : jcrContent.addNode("metadata", "nt:unstructured");
            metadata.setProperty("cq:model", MODEL_PATH);
            
            // Data Node
            Node dataNode = jcrContent.hasNode("data") ? jcrContent.getNode("data") : jcrContent.addNode("data", "nt:unstructured");
            dataNode.setProperty("cq:model", MODEL_PATH);
            
            // Master Node - Update properties here
            Node masterNode = dataNode.hasNode("master") ? dataNode.getNode("master") : dataNode.addNode("master", "nt:unstructured");
            
            setElementProperty(masterNode, "empId", empId);
            setElementProperty(masterNode, "empid", empId);
            setElementProperty(masterNode, "empName", empName);
            setElementProperty(masterNode, "email", email);
            
            // Make sure your property names match your CF Model!
            setElementProperty(masterNode, "mobileNumber", phoneNumber);
            setElementProperty(masterNode, "location", location);
            
            count++;
                writer.println("Created Content Fragment [" + count + "]: " + nodeName);
            }

            resolver.commit();
            writer.println("\n=== SUCCESS: Created " + count + " Content Fragments with all 5 populated fields ===");

        } catch (Exception e) {
            writer.println("EXCEPTION: " + e.getMessage());
            LOG.error("Failed to create Content Fragments", e);
        }
    }

    private void setElementProperty(Node node, String name, String value) throws Exception {
        node.setProperty(name, value);
        node.setProperty(name + "@ContentType", "text/plain");
    }
}