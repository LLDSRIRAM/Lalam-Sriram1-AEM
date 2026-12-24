package com.karthik.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Exporter;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collections;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "title",
    "picture",
    "slides"
})

@Model(adaptables = {Resource.class, SlingHttpServletRequest.class},
    resourceType =  "newsportal/components/export" ,
    // resourceType =  "/newsportal/components/export" , 
    //  for the entire json of the export component

     defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)

@Exporter(name = "jackson", extensions = "json")
public class Export {

    @ValueMapValue
    private String text;

    @ValueMapValue
    private String img;

    @ChildResource(name = "slides")
     List<Slides> slides;


    @JsonProperty("title")
    public String getText() {
        return text;
    }

    @JsonProperty("picture")
    public String getImg() {
        return img;
    }

    // public List<Slides> getSlides() {
    //     return slides;
    // }


    public List<Slides> getSlides() {
        if (slides == null) {
            return Collections.emptyList();
    }

        return slides.size() > 4 ? slides.subList(0, 4) : slides;
    }
}

// ---- url for the output for sling exporter--------
// http://localhost:4502/content/newsportal/us/en/jan/page-3/jcr:content/root/container/container/export.model.json
//   
