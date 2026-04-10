package com.mda.staffsystem.dao.root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mda.staffsystem.dao.AppUserDAO;
import com.mda.staffsystem.dao.NavbarDAO;
import com.mda.staffsystem.dao.StaffDAO;

@Component
public class AppDAOImpl implements AppDAO {

    @Autowired
    private AppUserDAO userDAO;

    @Autowired
    private NavbarDAO navbarDAO;

    @Autowired
    private StaffDAO staffDAO;

    // =============================
    // GETTERS (LIKE MEDCAST)
    // =============================

    @Override
    public AppUserDAO userDAO() {
        return userDAO;
    }

    @Override
    public NavbarDAO navbarDAO() {
        return navbarDAO;
    }

    @Override
    public StaffDAO staffDAO() {
        return staffDAO;
    }
}