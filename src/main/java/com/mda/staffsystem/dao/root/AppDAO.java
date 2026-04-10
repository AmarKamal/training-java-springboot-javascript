package com.mda.staffsystem.dao.root;

import com.mda.staffsystem.dao.AppUserDAO;
import com.mda.staffsystem.dao.NavbarDAO;
import com.mda.staffsystem.dao.StaffDAO;

public interface AppDAO {

    AppUserDAO userDAO();

    NavbarDAO navbarDAO();

    StaffDAO staffDAO();

}