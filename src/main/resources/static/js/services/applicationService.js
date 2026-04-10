import API from "../core/api.js";

const ApplicationService = {
    getAll:        (page = 1, size = 10) => API.get(`/api/application?page=${page}&size=${size}`),
    getById:       (id)                  => API.get(`/api/application/${id}`),
    create:        (data)                => API.post("/api/application", data),
    update:        (id, data)            => API.put(`/api/application/${id}`, data),
    delete:        (id)                  => API.delete(`/api/application/${id}`),
    getDepartments: ()                   => API.get("/api/application/departments")
};

export default ApplicationService;
