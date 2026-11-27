package com.example.demo.model;
 
import jakarta.persistence.*;
import lombok.*;

@Entity 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Department{
  @Id 
  @GeneratedValue ( strategy=GenerationType.IDENTITY)
  private long id;
  private String name;
  private String label;
  @Column (length = 2000)
  private String description;
}