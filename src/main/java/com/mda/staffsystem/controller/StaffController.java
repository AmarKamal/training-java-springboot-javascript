package com.mda.staffsystem.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mda.staffsystem.dao.root.AppDAO;
import com.mda.staffsystem.dto.StaffDTO;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @Autowired
    private AppDAO dao;

    // =============================
    // GET ALL
    // =============================
    // @GetMapping
    // public List<StaffDTO> getAll() {
    //     return dao.staffDAO().findAll();
    // }

    @GetMapping
    public Map<String, Object> getPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        List<StaffDTO> list = dao.staffDAO().findPage(page, size);
        Integer total = dao.staffDAO().count();

        return Map.of(
                "data", list,
                "page", page,
                "size", size,
                "total", total
        );
    }

    // =============================
    // GET BY ID
    // =============================
    @GetMapping("/{id}")
    public StaffDTO getById(@PathVariable Long id) {
        return dao.staffDAO().findById(id);
    }

    // =============================
    // CREATE
    // =============================
    @PostMapping
    public Map<String, String> create(@RequestBody StaffDTO dto) {
        dao.staffDAO().save(dto);
        return Map.of("status", "success");
    }

    // =============================
    // UPDATE
    // =============================
    @PutMapping("/{id}")
    public Map<String, String> update(@PathVariable Long id,
                                     @RequestBody StaffDTO dto) {
        dto.setStaffId(id);
        dao.staffDAO().update(dto);
        return Map.of("status", "success");
    }

    // =============================
    // DELETE
    // =============================
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        dao.staffDAO().delete(id);
        return Map.of("status", "success");
    }
}