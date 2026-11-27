package com.example.demo.controller;
import com.example.demo.model.Announcement;
import com.example.demo.service.AnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController 
@RequestMapping("/api/announcements")
@RequiredArgsConstructor


public class AnnouncementController { 
  private final AnnouncementService service;

  @GetMapping 
  public List<Announcement> getAll() { return service.findAll(); }
   

  @PostMapping 
  public Announcement create (@RequestBody Announcement a){return service.save(a);}

  @PostMapping ("/{id}")
  public Announcement update(@PathVariable long id,@RequestBody Announcement a){return service.update(id, a);}

  @DeleteMapping ("{id}") 
  public void delete(@PathVariable long id){
    service.delete(id);
  }
}
