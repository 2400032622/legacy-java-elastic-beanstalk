// Main JS for client-side helpers and flash message dismissals
document.addEventListener("DOMContentLoaded", function () {
    // Auto-dismiss alerts after 6 seconds
    const alerts = document.querySelectorAll(".alert-dismissible");
    alerts.forEach(function (alert) {
        setTimeout(function () {
            try {
                const bsAlert = new bootstrap.Alert(alert);
                bsAlert.close();
            } catch (e) {
                alert.style.display = 'none';
            }
        }, 6000);
    });

    // Client-side quick filter for tables
    const tableSearchInput = document.getElementById("tableSearchInput");
    if (tableSearchInput) {
        tableSearchInput.addEventListener("keyup", function () {
            const filterValue = this.value.toLowerCase();
            const rows = document.querySelectorAll(".searchable-table tbody tr");
            rows.forEach(function (row) {
                const text = row.textContent.toLowerCase();
                row.style.display = text.indexOf(filterValue) > -1 ? "" : "none";
            });
        });
    }
});
