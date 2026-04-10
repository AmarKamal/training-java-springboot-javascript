package com.mda.staffsystem.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mda.staffsystem.dto.NavbarDTO;

@Repository
public class NavbarDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // GET ALL ACTIVE NAVBAR
    public List<NavbarDTO> findAllActive() {

        String sql = "SELECT " +
                     "navbar_id AS navbarId, " +
                     "navbar_name AS navbarName, " +
                     "parent_id AS parentId, " +
                     "mapping_path AS mappingPath, " +
                     "icon, seq, status " +
                     "FROM navbar " +
                     "WHERE status = 1 " +
                     "ORDER BY parent_id, seq";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(NavbarDTO.class));
    }
}