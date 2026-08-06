package com.karthik.newsportal.core.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;

@Model(
    adaptables = Resource.class,
    adapters = ChildPagesModel.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class ChildPagesModel {

    @ValueMapValue
    private String path;

    @SlingObject
    private Resource resource;

    private List<Page> childPages;

    @PostConstruct
    protected void init() {

        childPages = new ArrayList<>();

        if (path == null || path.isEmpty()) {
            return;
        }

        PageManager pageManager = resource.getResourceResolver().adaptTo(PageManager.class);

        if (pageManager == null) {
            return;
        }

        Page parentPage = pageManager.getPage(path);

        if (parentPage == null) {
            return;
        }

        Iterator<Page> children = parentPage.listChildren();

        while (children.hasNext()) {
            childPages.add(children.next());
        }
    }

    public List<Page> getChildPages() {
        return childPages;
    }

    public String getPath() {
        return path;
    }
}
