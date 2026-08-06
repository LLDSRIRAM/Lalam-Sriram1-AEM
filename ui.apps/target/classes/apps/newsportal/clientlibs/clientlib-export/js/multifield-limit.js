(function (document, $) {
    "use strict";

    const MAX_ITEMS = 5;

    $(document).on("coral-collection:add", "coral-multifield", function (e) {

        const multifield = e.currentTarget;

        if (multifield.items.length > MAX_ITEMS) {

            // Remove the newly added item
            multifield.items.last().remove();

            // Show Coral Alert Dialog
            const dialog = new Coral.Dialog();
            dialog.header.innerHTML = "Error";
            dialog.content.innerHTML = "Maximum 4 items are allowed.";
            dialog.variant = "error";

            const okButton = new Coral.Button();
            okButton.label.textContent = "OK";
            okButton.variant = "primary";

            okButton.addEventListener("click", function () {
                dialog.hide();
            });

            dialog.footer.appendChild(okButton);
            document.body.appendChild(dialog);

            dialog.show();
        }

    });

})(document, Granite.$);