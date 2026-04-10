import ApplicationService from "../services/applicationService.js";

let currentTab = 1;
const TOTAL_TABS = 5;

document.addEventListener("DOMContentLoaded", init);

async function init() {
    await loadDepartments();

    const params = new URLSearchParams(window.location.search);
    const id = params.get("id");
    if (id) {
        document.getElementById("appId").value = id;
        await loadData(id);
    }

    document.getElementById("btnNext").addEventListener("click", nextTab);
    document.getElementById("btnPrev").addEventListener("click", prevTab);
    document.getElementById("btnSubmit").addEventListener("click", submitForm);
}

// =============================
// LOAD DEPARTMENTS INTO SELECT
// =============================
async function loadDepartments() {
    const depts = await ApplicationService.getDepartments();
    const sel = document.getElementById("deptId");
    depts.forEach(d => {
        const opt = document.createElement("option");
        opt.value = d.deptId;
        opt.textContent = d.deptName;
        sel.appendChild(opt);
    });
}

// =============================
// LOAD DATA FOR EDIT
// =============================
async function loadData(id) {
    const d = await ApplicationService.getById(id);

    // Section 1
    setValue("fullName",    d.fullName);
    setValue("icNumber",    d.icNumber);
    setValue("dateOfBirth", d.dateOfBirth);
    setValue("nationality", d.nationality);
    setRadio("gender",      d.gender);

    // Section 2
    setValue("email",    d.email);
    setValue("phone",    d.phone);
    setValue("address",  d.address);
    setValue("city",     d.city);
    setValue("postcode", d.postcode);

    // Section 3
    setValue("position",       d.position);
    setValue("deptId",         d.deptId);
    setValue("joinDate",       d.joinDate);
    setValue("salary",         d.salary);
    setValue("employmentType", d.employmentType);

    // Section 4
    setValue("educationLevel", d.educationLevel);
    setValue("institution",    d.institution);
    setValue("skills",         d.skills);
    setCheckbox("langEnglish",      d.langEnglish);
    setCheckbox("langMalay",        d.langMalay);
    setCheckbox("langMandarin",     d.langMandarin);
    setCheckbox("hasCertification", d.hasCertification);

    // Section 5
    setValue("remarks", d.remarks);
    setValue("status",  d.status);
}

// =============================
// TAB NAVIGATION
// =============================
function nextTab() {
    if (!validateTab(currentTab)) return;
    if (currentTab < TOTAL_TABS) showTab(currentTab + 1);
}

function prevTab() {
    if (currentTab > 1) showTab(currentTab - 1);
}

function showTab(num) {
    document.getElementById(`tab-${currentTab}`).classList.add("d-none");
    document.getElementById(`tab-${num}`).classList.remove("d-none");

    // Update step indicators
    updateSteps(num);

    currentTab = num;

    document.getElementById("btnPrev").classList.toggle("d-none", currentTab === 1);
    document.getElementById("btnNext").classList.toggle("d-none", currentTab === TOTAL_TABS);
    document.getElementById("btnSubmit").classList.toggle("d-none", currentTab !== TOTAL_TABS);

    if (currentTab === TOTAL_TABS) buildSummary();
}

function updateSteps(active) {
    for (let i = 1; i <= TOTAL_TABS; i++) {
        const el = document.getElementById(`step-${i}`);
        el.className = "d-flex align-items-center justify-content-center rounded-circle fw-bold";
        el.style.width = "36px";
        el.style.height = "36px";
        el.style.fontSize = "0.85rem";
        if (i < active) {
            el.classList.add("bg-success", "text-white");
        } else if (i === active) {
            el.classList.add("bg-primary", "text-white");
        } else {
            el.classList.add("bg-light", "text-muted", "border");
        }
    }
}

// =============================
// BASIC VALIDATION PER TAB
// =============================
function validateTab(tab) {
    const required = { 1: ["fullName"], 2: ["email"], 3: ["position"] };
    const fields = required[tab] || [];
    for (const id of fields) {
        const el = document.getElementById(id);
        if (el && !el.value.trim()) {
            el.classList.add("is-invalid");
            el.focus();
            return false;
        }
    }
    return true;
}

// =============================
// SUMMARY PREVIEW (TAB 5)
// =============================
function buildSummary() {
    const name     = val("fullName");
    const position = val("position");
    const dept     = document.getElementById("deptId").selectedOptions[0]?.text || "-";
    const empType  = val("employmentType");
    document.getElementById("summaryPreview").innerHTML = `
        <strong>${name}</strong> — ${position} | ${dept} | ${empType}
    `;
}

// =============================
// SUBMIT
// =============================
async function submitForm() {
    const id = document.getElementById("appId").value;

    const payload = {
        fullName: val("fullName"), dateOfBirth: val("dateOfBirth"),
        gender: getRadio("gender"), nationality: val("nationality"), icNumber: val("icNumber"),
        email: val("email"), phone: val("phone"), address: val("address"),
        city: val("city"), postcode: val("postcode"),
        position: val("position"), deptId: val("deptId") || null,
        joinDate: val("joinDate"), salary: val("salary") || null,
        employmentType: val("employmentType"),
        educationLevel: val("educationLevel"), institution: val("institution"),
        skills: val("skills"),
        hasCertification: chk("hasCertification"),
        langEnglish: chk("langEnglish"), langMalay: chk("langMalay"), langMandarin: chk("langMandarin"),
        remarks: val("remarks"), status: val("status") || 1
    };

    try {
        if (id) {
            await ApplicationService.update(id, payload);
        } else {
            await ApplicationService.create(payload);
        }
        window.location.href = "/page/application/list";
    } catch (e) {
        alert("Error saving. Please try again.");
    }
}

// =============================
// HELPERS
// =============================
const val  = (id) => document.getElementById(id)?.value ?? "";
const chk  = (id) => document.getElementById(id)?.checked ? 1 : 0;

function setValue(id, value) {
    const el = document.getElementById(id);
    if (el && value != null) el.value = value;
}

function setRadio(name, value) {
    const el = document.querySelector(`input[name="${name}"][value="${value}"]`);
    if (el) el.checked = true;
}

function getRadio(name) {
    return document.querySelector(`input[name="${name}"]:checked`)?.value ?? "";
}

function setCheckbox(id, value) {
    const el = document.getElementById(id);
    if (el) el.checked = value === 1 || value === true;
}
