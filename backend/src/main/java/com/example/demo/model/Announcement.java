package com.example.demo.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class Announcement {
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private long id;
  private String title;
  @Column(length=5000)
  private String content;
  private String category;
  private LocalDateTime publishedAt=LocalDateTime.now();
}