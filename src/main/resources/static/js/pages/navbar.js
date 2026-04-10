import NavbarService from "../services/navbarService.js";

document.addEventListener("DOMContentLoaded", loadNavbar);

async function loadNavbar() {

    const menuContainer = document.getElementById("navbar-menu");

    try {
        const list = await NavbarService.getAll();

        menuContainer.innerHTML = "";

        // MAIN MENU
        const parents = list.filter(m => m.parentId === 0);

        parents.forEach(parent => {

            let childrenHTML = "";

            const children = list.filter(c => c.parentId === parent.navbarId);

            children.forEach(child => {
                childrenHTML += `
                    <li>
                        <a href="/page/${child.mappingPath}" class="nav-link text-white">
                            <i class="bi ${child.icon}"></i>
                            ${child.navbarName}
                        </a>
                    </li>
                `;
            });

            menuContainer.innerHTML += `
                <li class="mt-3">
                    <div class="fw-bold">
                        <i class="bi ${parent.icon}"></i>
                        ${parent.navbarName}
                    </div>

                    <ul class="nav flex-column ms-3 mt-2">
                        ${childrenHTML}
                    </ul>
                </li>
            `;
        });

    } catch (e) {
        menuContainer.innerHTML = "<li>Error loading menu</li>";
    }
}