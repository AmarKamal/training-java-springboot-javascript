import API from "../core/api.js";

const StaffService = {

    getAll: (page = 1, size = 10) => API.get(`/api/staff?page=${page}&size=${size}`),

    getById: (id) => API.get(`/api/staff/${id}`),

    create: (data) => API.post("/api/staff", data),

    update: (id, data) => API.put(`/api/staff/${id}`, data),

    delete: (id) => API.delete(`/api/staff/${id}`)
};

export default StaffService;