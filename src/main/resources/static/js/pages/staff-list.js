import StaffService from "../services/staffService.js";

document.addEventListener("DOMContentLoaded", loadStaff);

async function loadStaff() {
    const table = document.getElementById("staff-body");

    try {
        // const data = await StaffService.getAll();
        const res = await StaffService.getAll(1, 10);
        const data = res.data;

        table.innerHTML = "";

        data.forEach((s, index) => {
            table.innerHTML += `
                <tr>
                    <td>${index + 1}</td>
                    <td>${s.staffNo}</td>
                    <td>${s.staffName}</td>
                    <td>${s.roleName || "-"}</td>
                    <td>${s.deptName || "-"}</td>
                    <td>
                        ${s.status === 1
                            ? '<span class="badge bg-success">Active</span>'
                            : '<span class="badge bg-danger">Inactive</span>'}
                    </td>
                    <td>
                        <button class="btn btn-sm btn-warning" onclick="edit(${s.staffId})">Edit</button>
                        <button class="btn btn-sm btn-danger" onclick="removeStaff(${s.staffId})">Delete</button>
                    </td>
                </tr>
            `;
        });

    } catch (e) {
        table.innerHTML = `<tr><td colspan="7">Error loading data</td></tr>`;
    }
}

window.removeStaff = async (id) => {
    if (confirm("Delete this staff?")) {
        await StaffService.delete(id);
        loadStaff();
    }
};

window.edit = (id) => {
    window.location.href = `/page/staff/form?id=${id}`;
};