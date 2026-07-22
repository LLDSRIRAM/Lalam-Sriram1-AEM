
package com.karthik.newsportal.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.ServletResolverConstants;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(service = Servlet.class,
           property = {
               ServletResolverConstants.SLING_SERVLET_PATHS + "=/bin/verifyPublish",
               ServletResolverConstants.SLING_SERVLET_METHODS + "=GET"
           })
public class VerifyPublishServlet extends SlingSafeMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response) 
            throws IOException {
        response.setContentType("text/plain");
        response.getWriter().write("Handler is active. Check logs for 'SUCCESS: Published page path'.");
    }
}