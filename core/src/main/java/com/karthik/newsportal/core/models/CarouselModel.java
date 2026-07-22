package com.karthik.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.List;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class CarouselModel {

    @ValueMapValue
    private String text;

    @ValueMapValue
    private String imagePath;

    @ChildResource(name = "slides")
    private List<Slide> slides;

    public String getText() {
        return text;
    }

    public String getImagePath() {
        return imagePath;
    }

    public List<Slide> getSlides() {
        return slides;
    }
}