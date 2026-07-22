package com.karthik.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.List;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Sliding {

    @ValueMapValue
    private String text;


    @ChildResource(name = "slides")
    private List<Slide1 > slides;

    public String getText() {
        return text;
    }

    public List<Slide1  > getSlides() {
        return slides;
    }
}

