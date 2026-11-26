package com.example.demo.service;

import com.example.demo.controller.AnnouncementController;
import com.example.demo.model.Announcement;
import com.example.demo.repository.AnnouncementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service 
@RequiredArgsConstructor 
public class AnnouncementService {

  private final AnnouncementRepository repo;
  
  public List<Announcement>findAll(){return repo. findAllByOrderByPublishedAtDesc();}
  public Announcement save(Announcement a){return repo.save(a);}
 
 public Announcement update(Long id, Announcement a) { a.setId(id); return repo.save(a); }
  public void delete(Long id){
    repo.deleteById(id);
  }
  
}
