document.addEventListener("DOMContentLoaded", () => {
    const username = sessionStorage.getItem("username") || "User";
    document.getElementById("username").innerText = "Welcome, " + username;
});