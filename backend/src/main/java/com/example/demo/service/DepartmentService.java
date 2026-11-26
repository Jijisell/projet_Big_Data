package com.example.demo.service;

import com.example.demo.model.Department;
import com.example.demo.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service 
@RequiredArgsConstructor 

public class DepartmentService {
  private final DepartmentRepository repo;

  public List<Department>findAll(){return repo.findAll();}
  
}
