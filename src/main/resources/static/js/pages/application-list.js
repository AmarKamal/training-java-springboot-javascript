import ApplicationService from "../services/applicationService.js";

document.addEventListener("DOMContentLoaded", loadList);

async function loadList() {
    const tbody = document.getElementById("app-body");
    try {
        const res = await ApplicationService.getAll(1, 20);
        const data = res.data;

        if (data.length === 0) {
            tbody.innerHTML = `<tr><td colspan="8" class="text-center text-muted py-3">No records found</td></tr>`;
            return;
        }

        tbody.innerHTML = data.map((a, i) => `
            <tr>
                <td>${i + 1}</td>
                <td>${a.fullName}</td>
                <td>${a.icNumber || "-"}</td>
                <td>${a.position || "-"}</td>
                <td>${a.deptName || "-"}</td>
                <td>${a.employmentType || "-"}</td>
                <td>${a.status == 1
                    ? '<span class="badge bg-success">Active</span>'
                    : '<span class="badge bg-danger">Inactive</span>'}</td>
                <td>
                    <button class="btn btn-sm btn-warning" onclick="editApp(${a.appId})">Edit</button>
                    <button class="btn btn-sm btn-danger" onclick="deleteApp(${a.appId})">Delete</button>
                </td>
            </tr>
        `).join("");
    } catch (e) {
        tbody.innerHTML = `<tr><td colspan="8" class="text-center text-danger">Error loading data</td></tr>`;
    }
}

window.editApp = (id) => {
    window.location.href = `/page/application/form?id=${id}`;
};

window.deleteApp = async (id) => {
    if (confirm("Delete this application?")) {
        await ApplicationService.delete(id);
        loadList();
    }
};
