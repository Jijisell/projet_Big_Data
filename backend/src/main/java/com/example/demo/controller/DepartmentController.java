package com.example.demo.controller;
import com.example.demo.service.DepartmentService;
import com.example.demo.model.Department;
import com.example.demo.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;



@RestController 
@RequestMapping("/api/departements")
@RequiredArgsConstructor 
public class DepartmentController {
  private final DepartmentService service;
  @GetMapping 
public List<Department> getAll() { return service.findAll(); }
  
  }
  
  

