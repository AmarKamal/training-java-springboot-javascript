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

import com.mda.staffsystem.dao.EmployeeApplicationDAO;
import com.mda.staffsystem.dao.DepartmentDAO;
import com.mda.staffsystem.dto.DepartmentDTO;
import com.mda.staffsystem.dto.EmployeeApplicationDTO;

@RestController
@RequestMapping("/api/application")
public class EmployeeApplicationController {

    @Autowired
    private EmployeeApplicationDAO applicationDAO;

    @Autowired
    private DepartmentDAO departmentDAO;

    // =============================
    // GET ALL (PAGINATED)
    // =============================
    @GetMapping
    public Map<String, Object> getPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {

        List<EmployeeApplicationDTO> list = applicationDAO.findPage(page, size);
        int total = applicationDAO.count();

        return Map.of("data", list, "page", page, "size", size, "total", total);
    }

    // =============================
    // GET BY ID
    // =============================
    @GetMapping("/{id}")
    public EmployeeApplicationDTO getById(@PathVariable Long id) {
        return applicationDAO.findById(id);
    }

    // =============================
    // CREATE
    // =============================
    @PostMapping
    public Map<String, String> create(@RequestBody EmployeeApplicationDTO dto) {
        applicationDAO.save(dto);
        return Map.of("status", "success");
    }

    // =============================
    // UPDATE
    // =============================
    @PutMapping("/{id}")
    public Map<String, String> update(@PathVariable Long id, @RequestBody EmployeeApplicationDTO dto) {
        dto.setAppId(id);
        applicationDAO.update(dto);
        return Map.of("status", "success");
    }

    // =============================
    // DELETE
    // =============================
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        applicationDAO.delete(id);
        return Map.of("status", "success");
    }

    // =============================
    // GET DEPARTMENTS (for select)
    // =============================
    @GetMapping("/departments")
    public List<DepartmentDTO> getDepartments() {
        return departmentDAO.findAll();
    }
}
