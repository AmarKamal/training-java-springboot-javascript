package com.mda.staffsystem.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mda.staffsystem.dto.PageDTO;

@Repository
public class PageDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // =============================
    // GET ALL ACTIVE PAGE BY MODULE
    // =============================
    public List<PageDTO> findPagesByModule(Integer moduleId) {

        String sql = "SELECT " +
                     "page_id AS pageId, " +
                     "page_module AS pageModule, " +
                     "mapping_path AS mappingPath, " +
                     "page_sources AS pageSources, " +
                     "title_page AS titlePage, " +
                     "status " +
                     "FROM page_web " +
                     "WHERE page_module = ? AND status = 1";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(PageDTO.class),
                moduleId);
    }
}