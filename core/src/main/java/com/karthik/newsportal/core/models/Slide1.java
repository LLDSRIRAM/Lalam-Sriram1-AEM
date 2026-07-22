package com.karthik.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Slide1 {

    @ValueMapValue
    private String itemtext;

    @ValueMapValue
    private String img;

    public String getItemtext() {
        return itemtext;
    }
    public String getImg() {
        return img;
    }


}