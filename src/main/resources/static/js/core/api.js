import CONFIG from "./config.js";

const API = {

    async request(method, url, data = null) {
        const options = {
            method,
            headers: {
                "Content-Type": "application/json"
            }
        };

        if (data) {
            options.body = JSON.stringify(data);
        }

        // const response = await fetch(CONFIG.BASE_URL + url, options);

        const response = await fetch(CONFIG.BASE_URL + url, {
            method,
            headers: {
                "Content-Type": "application/json"
            },
            credentials: "include",   // VERY IMPORTANT
            body: data ? JSON.stringify(data) : null
        });

        if (!response.ok) {
            throw new Error("API error");
        }

        return response.json();
    },

    get(url) {
        return this.request("GET", url);
    },

    post(url, data) {
        return this.request("POST", url, data);
    },

    put(url, data) {
        return this.request("PUT", url, data);
    },

    delete(url) {
        return this.request("DELETE", url);
    }

};

export default API;