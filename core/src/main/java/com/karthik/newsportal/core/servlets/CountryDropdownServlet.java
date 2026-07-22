package com.karthik.newsportal.core.servlets;

import com.adobe.granite.ui.components.ds.DataSource;
import com.adobe.granite.ui.components.ds.SimpleDataSource;
import com.adobe.granite.ui.components.ds.ValueMapResource;
import com.day.cq.dam.api.Asset;
import org.apache.commons.io.IOUtils;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.*;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.apache.sling.api.wrappers.ValueMapDecorator;
import org.json.JSONArray;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.resourceTypes=apps/aemtutorials/dropdown",
                "sling.servlet.methods=" + HttpConstants.METHOD_GET
        }
)
public class CountryDropdownServlet extends SlingSafeMethodsServlet {

    private static final String JSON_PATH = "/content/dam/newsportal/country.json";

    @Override
    protected void doGet(SlingHttpServletRequest request,
                         SlingHttpServletResponse response)
            throws ServletException, IOException {

        ResourceResolver resolver = request.getResourceResolver();

        Resource resource = resolver.getResource(JSON_PATH);

        if (resource == null) {
            return;
        }

        Asset asset = resource.adaptTo(Asset.class);

        if (asset == null) {
            return;
        }

        InputStream inputStream = asset.getOriginal().getStream();

        String json = IOUtils.toString(inputStream, StandardCharsets.UTF_8);

        JSONArray array = new JSONArray(json);

        List<Resource> resourceList = new ArrayList<>();

        for (int i = 0; i < array.length(); i++) {

            org.json.JSONObject object = array.getJSONObject(i);

            ValueMap vm = new ValueMapDecorator(new HashMap<>());

            vm.put("text", object.getString("text"));
            vm.put("value", object.getString("value"));

            resourceList.add(new ValueMapResource(
                    resolver,
                    new ResourceMetadata(),
                    "nt:unstructured",
                    vm));
        }

        DataSource ds = new SimpleDataSource(resourceList.iterator());

        request.setAttribute(DataSource.class.getName(), ds);
    }
}