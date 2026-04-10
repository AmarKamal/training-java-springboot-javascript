import StaffService from "../services/staffService.js";

document.addEventListener("DOMContentLoaded", init);

async function init() {

    const params = new URLSearchParams(window.location.search);
    const id = params.get("id");

    if (id) {
        const data = await StaffService.getById(id);

        document.getElementById("staffId").value = data.staffId;
        document.getElementById("staffNo").value = data.staffNo;
        document.getElementById("staffName").value = data.staffName;
        document.getElementById("staffAge").value = data.staffAge;
        document.getElementById("gender").value = data.gender;
        document.getElementById("status").value = data.status;
        document.getElementById("roleId").value = data.roleId;
        document.getElementById("deptId").value = data.deptId;
    }

    document.getElementById("staffForm").addEventListener("submit", submitForm);
}

async function submitForm(e) {
    e.preventDefault();

    const id = document.getElementById("staffId").value;

    const data = {
        staffNo: document.getElementById("staffNo").value,
        staffName: document.getElementById("staffName").value,
        staffAge: document.getElementById("staffAge").value,
        gender: document.getElementById("gender").value,
        status: document.getElementById("status").value,
        roleId: document.getElementById("roleId").value,
        deptId: document.getElementById("deptId").value
    };

    if (id) {
        await StaffService.update(id, data);
    } else {
        await StaffService.create(data);
    }

    window.location.href = "/page/staff";
}