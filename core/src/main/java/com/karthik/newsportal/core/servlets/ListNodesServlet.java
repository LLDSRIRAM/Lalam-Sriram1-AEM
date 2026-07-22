package com.karthik.newsportal.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.json.JSONArray;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Property;
import javax.jcr.PropertyIterator;
import javax.jcr.Session;
import javax.jcr.Value;
import javax.jcr.query.Query;
import javax.jcr.query.QueryManager;
import javax.jcr.query.QueryResult;
import javax.jcr.query.Row;
import javax.jcr.query.RowIterator;
import javax.servlet.Servlet;
import java.io.IOException;

@Component(service = Servlet.class, property = {
        "sling.servlet.methods=" + HttpConstants.METHOD_GET,
        "sling.servlet.paths=" + "/bin/apps/newsportal/components/ramu"
})
public class ListNodesServlet extends SlingSafeMethodsServlet {

    private static final long serialVersionUID = 7762806638577908286L;

    private static final Logger LOGGER = LoggerFactory.getLogger(ListNodesServlet.class);

    @Override
    protected void doGet(SlingHttpServletRequest request,
            SlingHttpServletResponse response) throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {

            String path = request.getParameter("path");
            String nodeType = request.getParameter("nodeType");

            // Validate input parameters
            if (path == null || path.trim().isEmpty()) {
                response.setStatus(SlingHttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(
                        "{\"error\":\"Missing required parameter: path\"}");
                return;
            }

            if (nodeType == null || nodeType.trim().isEmpty()) {
                response.setStatus(SlingHttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write(
                        "{\"error\":\"Missing required parameter: nodeType\"}");
                return;
            }

            ResourceResolver resourceResolver = request.getResourceResolver();

            Session session = resourceResolver.adaptTo(Session.class);

            if (session == null) {
                response.setStatus(
                        SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write(
                        "{\"error\":\"Unable to obtain JCR Session\"}");
                return;
            }

            QueryManager queryManager = session.getWorkspace().getQueryManager();

            String queryString = "SELECT * FROM [" + nodeType + "] " +
                    "WHERE ISDESCENDANTNODE('" + path + "')";

            LOGGER.info("Executing Query: {}", queryString);

            Query query = queryManager.createQuery(queryString, Query.JCR_SQL2);

            QueryResult queryResult = query.execute();

            RowIterator rowIterator = queryResult.getRows();

            JSONObject resultJson = new JSONObject();

            int count = 0;

            while (rowIterator.hasNext()) {

                Row row = rowIterator.nextRow();

                JSONObject nodeProperties = new JSONObject();

                PropertyIterator propertyIterator = row.getNode().getProperties();

                while (propertyIterator.hasNext()) {

                    Property property = propertyIterator.nextProperty();

                    try {

                        if (property.isMultiple()) {

                            JSONArray values = new JSONArray();

                            for (Value value : property.getValues()) {
                                values.put(value.getString());
                            }

                            nodeProperties.put(
                                    property.getName(),
                                    values);

                        } else {

                            nodeProperties.put(
                                    property.getName(),
                                    property.getString());
                        }

                    } catch (Exception ex) {

                        LOGGER.warn(
                                "Unable to read property {}",
                                property.getName(),
                                ex);
                    }
                }

                nodeProperties.put(
                        "nodePath",
                        row.getNode().getPath());

                resultJson.put(
                        "node-" + (++count),
                        nodeProperties);
            }

            resultJson.put("totalNodes", count);

            response.getWriter().write(resultJson.toString(4));

        } catch (Exception e) {

            LOGGER.error("Exception occurred while fetching nodes", e);

            response.setStatus(
                    SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            response.getWriter().write(
                    new JSONObject()
                            .put("error", e.getMessage())
                            .toString());
        }
    }
}

// output d-9 sling servlet
// http://localhost:4502/bin/apps/newsportal/components/ramu?path=/content/newsportal&nodeType=cq:Page