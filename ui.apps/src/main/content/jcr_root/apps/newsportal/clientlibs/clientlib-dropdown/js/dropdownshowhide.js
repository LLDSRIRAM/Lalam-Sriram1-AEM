(function (document, $) {
    "use strict";

    function toggle(dropdown) {

        var value = dropdown.value;

        var target = dropdown.dataset.cqDialogDropdownShowhideTarget;

        if (!target) {
            return;
        }

        $(target).each(function () {

            var $container = $(this);

            var targetValue = $container.data("showhidetargetvalue");

            if (targetValue === value) {
                $container.removeClass("hide");
            } else {
                $container.addClass("hide");
            }

        });

    }

    $(document).on("foundation-contentloaded", function () {

        $(".cq-dialog-dropdown-showhide").each(function () {

            Coral.commons.ready(this, function (component) {
                toggle(component);
            });

        });

    });

    $(document).on("change", ".cq-dialog-dropdown-showhide", function () {

        Coral.commons.ready(this, function (component) {
            toggle(component);
        });

    });

})(document, Granite.$);