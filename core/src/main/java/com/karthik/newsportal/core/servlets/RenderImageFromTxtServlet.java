package com.karthik.newsportal.core.servlets;

// package com.karthik.newsportal.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletPaths;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

@Component(service = Servlet.class)
@SlingServletPaths("/bin/newsportal/fetch-image")
public class RenderImageFromTxtServlet extends SlingSafeMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(RenderImageFromTxtServlet.class);

    // Path to your text file storing the DAM image path
    private static final String TXT_FILE_PATH = "/content/dam/newsportal/image.txt";

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        ResourceResolver resolver = request.getResourceResolver();

        // 1. Read the image path from image.txt
        String imagePath = getImagePathFromTxt(resolver, TXT_FILE_PATH);

        if (imagePath == null || imagePath.trim().isEmpty()) {
            response.sendError(SlingHttpServletResponse.SC_NOT_FOUND, "Could not read image path from text file.");
            return;
        }

        imagePath = imagePath.trim(); // Removes any hidden trailing spaces or newline characters

        // 2. Resolve the original binary node of the image asset
        String originalRenditionPath = imagePath + "/jcr:content/renditions/original/jcr:content";
        Resource binaryResource = resolver.getResource(originalRenditionPath);

        if (binaryResource == null) {
            // Fallback check if path structure differs
            binaryResource = resolver.getResource(imagePath + "/jcr:content");
        }

        if (binaryResource == null) {
            response.sendError(SlingHttpServletResponse.SC_NOT_FOUND, "Target image asset not found at path: " + imagePath);
            return;
        }

        // 3. Stream the binary content to response output
        try (InputStream inputStream = binaryResource.adaptTo(InputStream.class);
             OutputStream outputStream = response.getOutputStream()) {

            if (inputStream == null) {
                response.sendError(SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to adapt image binary to InputStream");
                return;
            }

            // Set dynamic MIME type based on file extension
            String mimeType = getMimeType(imagePath);
            response.setContentType(mimeType);

            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            outputStream.flush();

        } catch (Exception e) {
            LOG.error("Error streaming image from path: {}", imagePath, e);
            response.sendError(SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error serving image");
        }
    }

    /**
     * Reads the image path line from the DAM text asset.
     */
    private String getImagePathFromTxt(ResourceResolver resolver, String txtFilePath) {
        String binaryPath = txtFilePath + "/jcr:content/renditions/original/jcr:content";
        Resource txtBinaryResource = resolver.getResource(binaryPath);

        if (txtBinaryResource == null) {
            txtBinaryResource = resolver.getResource(txtFilePath + "/jcr:content");
        }

        if (txtBinaryResource == null) {
            LOG.error("Text file not found at path: {}", txtFilePath);
            return null;
        }

        try (InputStream inputStream = txtBinaryResource.adaptTo(InputStream.class)) {
            if (inputStream != null) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                return reader.readLine(); // Reads "/content/dam/ramu/clear-sky-nature.jpg"
            }
        } catch (IOException e) {
            LOG.error("Error reading text file content: {}", txtFilePath, e);
        }
        return null;
    }

    /**
     * Determines proper image content-type headers.
     */
    private String getMimeType(String path) {
        String lowerPath = path.toLowerCase();
        if (lowerPath.endsWith(".png")) return "image/png";
        if (lowerPath.endsWith(".gif")) return "image/gif";
        if (lowerPath.endsWith(".webp")) return "image/webp";
        if (lowerPath.endsWith(".svg")) return "image/svg+xml";
        return "image/jpeg"; // Default for .jpg / .jpeg
    }
}