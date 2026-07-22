package com.karthik.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Header1 {

    @ValueMapValue(name = "text")
    private String text;

    @ValueMapValue
    private String dob;

    public String getText() {
        return text;
    }

    public String getDob() {
        return dob;
    }
}