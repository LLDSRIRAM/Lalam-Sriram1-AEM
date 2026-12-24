(function ($, $(document)) {
    "use strict";

    $(document).on("foundation-contentloaded", function (e) {
        var $container = $(e.target);
        
        // Target elements using classes defined in dialog XML
        var $inheritCheckbox = $container.find(".cq-dialog-inherit-featured-text");
        var $textField = $container.find(".cq-dialog-custom-text-input").find("input");
        var $decorativeCheckbox = $container.find(".cq-dialog-is-decorative");

        if (!$inheritCheckbox.length || !$textField.length) {
            return;
        }

        // Get the current page JCR path (e.g. /content/newsportal/us/en/jan/page-1)
        var pagePath = Granite.author.ContentFrame.getContentPath();

        // 1. Function to fetch page property and toggle textfield state
        function updateInheritedTextState() {
            var isInheritChecked = $inheritCheckbox.find("coral-checkbox").prop("checked") || $inheritCheckbox.prop("checked");
            var isDecorativeChecked = $decorativeCheckbox.find("coral-checkbox").prop("checked") || $decorativeCheckbox.prop("checked");

            if (isDecorativeChecked) {
                $textField.val("");
                $textField.prop("disabled", true);
                $inheritCheckbox.find("input").prop("disabled", true);
                return;
            } else {
                $inheritCheckbox.find("input").prop("disabled", false);
            }

            if (isInheritChecked) {
                // Fetch current page's jcr:content properties
                $.get(pagePath + "/_jcr_content.json")
                    .done(function (data) {
                        // "textProperty" is the property name saved in your custom Page Properties tab
                        var pageText = data.textProperty || "";
                        $textField.val(pageText);
                        $textField.prop("disabled", true);
                    })
                    .fail(function () {
                        console.error("Failed to fetch page properties from: " + pagePath);
                    });
            } else {
                $textField.prop("disabled", false);
            }
        }

        // Initial setup on dialog open
        updateInheritedTextState();

        // Event listener for "Inherit featured text" checkbox
        $inheritCheckbox.on("change", function () {
            updateInheritedTextState();
        });

        // Event listener for "Don't provide alt text" (Decorative) checkbox
        $decorativeCheckbox.on("change", function () {
            updateInheritedTextState();
        });
    });
})(Granite.$, $(document));