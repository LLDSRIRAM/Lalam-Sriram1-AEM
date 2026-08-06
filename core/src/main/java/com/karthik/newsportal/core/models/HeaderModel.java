package com.karthik.newsportal.core.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;

@Model(
        adaptables = {
                SlingHttpServletRequest.class,
                Resource.class
        },
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class HeaderModel {

    private static final Logger LOG = LoggerFactory.getLogger(HeaderModel.class);

    @ValueMapValue
    private String path;

    @SlingObject
    private ResourceResolver resourceResolver;

    private List<Page> childPages;

    @PostConstruct
    protected void init() {

        childPages = new ArrayList<>();

        LOG.info("========== HeaderModel Started ==========");
        LOG.info("Authored Path : {}", path);

        if (path == null || path.trim().isEmpty()) {
            LOG.warn("Path is null or empty.");
            return;
        }

        PageManager pageManager = resourceResolver.adaptTo(PageManager.class);

        if (pageManager == null) {
            LOG.error("Unable to adapt ResourceResolver to PageManager.");
            return;
        }

        Page parentPage = pageManager.getPage(path);

        if (parentPage == null) {
            LOG.warn("No page found at path: {}", path);
            return;
        }

        Iterator<Page> children = parentPage.listChildren();

        while (children.hasNext()) {
            Page child = children.next();
            childPages.add(child);

            LOG.info("Child Page : {}", child.getPath());
        }

        LOG.info("Total Child Pages : {}", childPages.size());
        LOG.info("========== HeaderModel Completed ==========");
    }

    public String getPath() {
        return path;
    }

    public List<Page> getChildPages() {
        return childPages;
    }
}