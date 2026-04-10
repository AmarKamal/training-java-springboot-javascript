import AuthService from "../services/authService.js";

document.getElementById("loginForm").addEventListener("submit", login);

async function login(e) {
    e.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    const errorDiv = document.getElementById("error");

    try {
        await AuthService.login({ username, password });

        // ✅ redirect after successful login
        window.location.href = "/page/dashboard";

    } catch (err) {
        errorDiv.innerText = "Invalid username or password";
    }
}