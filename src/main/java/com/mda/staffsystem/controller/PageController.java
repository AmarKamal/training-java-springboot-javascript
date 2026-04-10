package com.mda.staffsystem.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.mda.staffsystem.dao.NavbarDAO;
import com.mda.staffsystem.dao.PageDAO;
import com.mda.staffsystem.dto.PageDTO;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("/page")
public class PageController {

    @Autowired
    private PageDAO pageDAO;

    @Autowired
    private NavbarDAO navbarDAO;

    private Map<String, String> pageCache = new HashMap<>();

    // =============================
    // INIT CACHE
    // =============================
    @PostConstruct
    public void init() {
        loadPageCache();
    }

    private void loadPageCache() {

        pageCache.clear();

        List<PageDTO> pages = pageDAO.findPagesByModule(1);

        for (PageDTO page : pages) {
            pageCache.put(page.getMappingPath(), page.getPageSources());
        }

        System.out.println("Loaded " + pageCache.size() + " pages");
    }

    // =============================
    // MAIN HANDLER
    // =============================
    @RequestMapping("/*/**")
    public ModelAndView handlePage(HttpServletRequest request, HttpSession session) {

        // 🔒 AUTH CHECK
        if (!isLoggedIn(session)) {
            return new ModelAndView("redirect:/login");
        }

        String uri = extractUri(request);

        String view = resolveView(uri);

        ModelAndView mav = new ModelAndView(view);

        // 🔥 GLOBAL DATA
        mav.addObject("navbarList", navbarDAO.findAllActive());

        // Pass logged-in user to all pages
        com.mda.staffsystem.dto.AppUserDTO user =
            (com.mda.staffsystem.dto.AppUserDTO) session.getAttribute("user");
        if (user != null) {
            mav.addObject("loggedUser", user);
        }

        // Pass current URI for active menu highlighting
        mav.addObject("currentUri", request.getServletPath());

        return mav;
    }

    // =============================
    // HELPER METHODS
    // =============================

    private boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("user") != null;
    }

    private String extractUri(HttpServletRequest request) {
        return request.getServletPath().replaceFirst("^/page/", "");
    }

    private String resolveView(String uri) {

        String view = pageCache.get(uri);

        if (view == null) {
            return "error/404";
        }

        return view;
    }
}
