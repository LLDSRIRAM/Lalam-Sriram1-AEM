package com.karthik.newsportal.core.models;

import com.adobe.cq.wcm.core.components.models.Image;
import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;
import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.Via;
import org.apache.sling.models.annotations.injectorspecific.ScriptVariable;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.SlingObject;
import org.apache.sling.models.annotations.via.ResourceSuperType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@Model(
        adaptables = {
                SlingHttpServletRequest.class,
                Resource.class
        },
        adapters = {
                Image.class,
                CustomImageModel.class
        },
        resourceType = "newsportal/components/image",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class CustomImageModel implements Image {

    private static final Logger LOG =
            LoggerFactory.getLogger(CustomImageModel.class);

    /**
     * Current request.
     */
    @Self
    private SlingHttpServletRequest request;

    /**
     * Delegate to the Core Image component.
     */
    @Self
    @Via(type = ResourceSuperType.class)
    private Image delegateImage;

    /**
     * Current component resource.
     *
     * @Self is important here because the model can be adapted
     * from either SlingHttpServletRequest or Resource.
     */
    @Self
    private Resource currentResource;

    /**
     * Resource resolver.
     */
    @SlingObject
    private ResourceResolver resourceResolver;

    /**
     * Current page.
     */
    @ScriptVariable
    private Page currentPage;

    private String resolvedAltText;

    @PostConstruct
    protected void init() {

        LOG.info("========== [CustomImageModel] Init Started ==========");

        // ---------------------------------------------------------
        // STEP 1: RESOLVE RESOURCE
        // ---------------------------------------------------------

        if (currentResource == null && request != null) {
            currentResource = request.getResource();
        }

        if (currentResource != null && resourceResolver == null) {
            resourceResolver = currentResource.getResourceResolver();
        }

        if (resourceResolver == null && request != null) {
            resourceResolver = request.getResourceResolver();
        }

        LOG.info(
                "[Step 1] request: {}, resource: {}, resolver: {}",
                request != null ? "AVAILABLE" : "NULL",
                currentResource != null
                        ? currentResource.getPath()
                        : "NULL",
                resourceResolver != null
                        ? "AVAILABLE"
                        : "NULL"
        );

        // ---------------------------------------------------------
        // STEP 2: RESOLVE CURRENT PAGE
        // ---------------------------------------------------------

        Page targetPage = currentPage;

        LOG.info(
                "[Step 2] Injected currentPage: {}",
                targetPage != null
                        ? targetPage.getPath()
                        : "NULL"
        );

        /*
         * If @ScriptVariable currentPage is not available,
         * find the containing page from the component resource.
         */
        if (targetPage == null
                && currentResource != null
                && resourceResolver != null) {

            PageManager pageManager =
                    resourceResolver.adaptTo(PageManager.class);

            if (pageManager != null) {

                targetPage =
                        pageManager.getContainingPage(currentResource);

                LOG.info(
                        "[Step 2] Page resolved using PageManager: {}",
                        targetPage != null
                                ? targetPage.getPath()
                                : "NULL"
                );
            } else {
                LOG.warn("[Step 2] PageManager could not be adapted.");
            }
        }

        // ---------------------------------------------------------
        // STEP 3: READ PAGE PROPERTY
        // ---------------------------------------------------------

        String pageText = null;

        if (targetPage != null) {

            ValueMap pageProperties =
                    targetPage.getProperties();

            pageText =
                    pageProperties.get(
                            "textProperty",
                            String.class
                    );

            LOG.info(
                    "[Step 3] Page Path: {}",
                    targetPage.getPath()
            );

            LOG.info(
                    "[Step 3] textProperty: '{}'",
                    pageText
            );

        } else {

            LOG.warn(
                    "[Step 3] Target page is NULL. " +
                    "Cannot read page property."
            );
        }

        // ---------------------------------------------------------
        // STEP 4: READ COMPONENT PROPERTIES
        // ---------------------------------------------------------

        boolean inheritTextFromPage = false;
        String componentAlt = null;

        if (currentResource != null) {

            ValueMap componentProperties =
                    currentResource.getValueMap();

            inheritTextFromPage =
                    componentProperties.get(
                            "inheritTextFromPage",
                            false
                    );

            /*
             * If you are also using altValueFromPage,
             * consider it as another way to enable inheritance.
             */
            boolean altValueFromPage =
                    componentProperties.get(
                            "altValueFromPage",
                            false
                    );

            inheritTextFromPage =
                    inheritTextFromPage || altValueFromPage;

            componentAlt =
                    componentProperties.get(
                            "alt",
                            String.class
                    );

            LOG.info(
                    "[Step 4] inheritTextFromPage: {}",
                    inheritTextFromPage
            );

            LOG.info(
                    "[Step 4] componentAlt: '{}'",
                    componentAlt
            );
        }

        // ---------------------------------------------------------
        // STEP 5: RESOLVE FINAL ALT TEXT
        // ---------------------------------------------------------

        if (!inheritTextFromPage
                && StringUtils.isNotBlank(componentAlt)) {

            /*
             * Component alt text has priority when
             * inheritance is disabled.
             */
            resolvedAltText = componentAlt;

            LOG.info(
                    "[Step 5] Using component alt: '{}'",
                    resolvedAltText
            );

        } else if (StringUtils.isNotBlank(pageText)) {

            /*
             * Read alt text from page property.
             */
            resolvedAltText = pageText;

            LOG.info(
                    "[Step 5] Using page textProperty: '{}'",
                    resolvedAltText
            );

        } else {

            /*
             * Final fallback to Core Image delegate.
             */
            resolvedAltText =
                    delegateImage != null
                            ? delegateImage.getAlt()
                            : "";

            LOG.info(
                    "[Step 5] Using delegate alt: '{}'",
                    resolvedAltText
            );
        }

        LOG.info(
                "[Summary] Final resolvedAltText: '{}'",
                resolvedAltText
        );

        LOG.info(
                "========== [CustomImageModel] Init Completed =========="
        );
    }

    public String getResolvedAltText() {
        return resolvedAltText;
    }

    @Override
    public String getAlt() {
        return getResolvedAltText();
    }

    @Override
    public boolean isDecorative() {
        return delegateImage != null
                && delegateImage.isDecorative();
    }

    @Override
    public String getSrc() {
        return delegateImage != null
                ? delegateImage.getSrc()
                : null;
    }

    @Override
    public String getFileReference() {
        return delegateImage != null
                ? delegateImage.getFileReference()
                : null;
    }
}