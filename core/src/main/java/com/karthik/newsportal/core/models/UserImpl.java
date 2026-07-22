package com.karthik.newsportal.core.models;

import java.util.Objects;

import javax.annotation.PostConstruct;
import javax.jcr.Node;
import javax.jcr.RepositoryException;
import javax.jcr.Session;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Model(adaptables = SlingHttpServletRequest.class, adapters = User.class, resourceType = UserImpl.RESOURCE_TYPE, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class UserImpl implements User {

    protected static final String RESOURCE_TYPE = "newsportal/components/content";

    private static final Logger LOGGER = LoggerFactory.getLogger(UserImpl.class);

    @ValueMapValue
    private String id;

    @ValueMapValue
    private String name;

    @ValueMapValue
    private String gender;

    @ValueMapValue
    private String address;

    @SlingObject
    private SlingHttpServletRequest request;

    @PostConstruct
    protected void init() {

        Resource resource = request.getResource();

        Node node = resource.adaptTo(Node.class);

        Session session = resource.getResourceResolver().adaptTo(Session.class);

        if (node == null || session == null) {
            LOGGER.error("Unable to access JCR Node or Session.");
            return;
        }

        try {

            if (!node.hasProperty("id") || node.getProperty("id").getString().isEmpty()) {

                String generatedId = IDGenerator.generateUniqueID();

                node.setProperty("id", generatedId);

                session.save();

                this.id = generatedId;

                LOGGER.info("Generated new ID: {}", generatedId);

            } else {

                this.id = node.getProperty("id").getString();

                LOGGER.info("Existing ID: {}", this.id);
            }

        } catch (RepositoryException e) {

            LOGGER.error("Error while generating ID", e);
        }
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getGender() {
        return gender;
    }

    @Override
    public String getAddress() {
        return address;
    }
}