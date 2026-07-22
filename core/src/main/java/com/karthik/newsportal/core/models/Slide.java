package com.karthik.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.List;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Slide {

    @ValueMapValue
    private String itemtext;

    @ChildResource(name = "subitems")
    private List<SubItem> subitems;

    public String getItemtext() {
        return itemtext;
    }

    public List<SubItem> getSubitems() {
        return subitems;
    }
}