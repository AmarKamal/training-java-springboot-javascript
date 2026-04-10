import API from "../core/api.js";

const NavbarService = {
    getAll: () => API.get("/api/navbar")
};

export default NavbarService;