document.addEventListener("DOMContentLoaded", function() {
    const forms = document.querySelectorAll("form");
    forms.forEach(form => {
        form.addEventListener("submit", function() {
            const spinner = document.getElementById("spinner");
            if (spinner) spinner.style.display = "block";
        });
    });
});