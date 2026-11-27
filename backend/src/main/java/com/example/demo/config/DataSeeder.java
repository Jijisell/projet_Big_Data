package com.example.demo.config;

import com.example.demo.model.Announcement;
import com.example.demo.model.Department;
import com.example.demo.repository.AnnouncementRepository;
import com.example.demo.repository.DepartmentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(DepartmentRepository d, AnnouncementRepository a) {
        return args -> {
            if (d.count() == 0) {
                d.save(department("Computer Science", "Département d'Informatique",
                    "The Computer Science Department at M'hamed Bougara University of Boumerdes (UMBB) offers Licence, Professional Licence, and Engineering programs focused on software engineering, web development, and artificial intelligence."));
                d.save(department("Chemistry", "Département de Chimie",
                    "The Department of Chemistry at M'hamed Bougara University of Boumerdes (UMBB) offers undergraduate and postgraduate programs covering various disciplines of chemistry."));
                d.save(department("Mathematics", "Département de Mathématiques",
                    "The Department of Mathematics at the University of Boumerdes is dedicated to excellence in teaching and research in mathematical sciences."));
                d.save(department("Physics", "Département de Physique",
                    "The Department of Physics at the University of Boumerdes is dedicated to excellence in teaching and research in the physical sciences."));
                d.save(department("Biology", "Département de Biologie",
                    "The Department of Biology at M'hamed Bougara University of Boumerdes (UMBB) is part of the Faculty of Science."));
                d.save(department("Agronomy", "Département d'Agronomie",
                    "The Department of Agronomy at M'hamed Bougara University of Boumerdes (UMBB) is dedicated to advancing agricultural sciences through comprehensive education and research."));
            }
            if (a.count() == 0) {
                a.save(announcement("Rentrée universitaire", "Academic",
                    "La rentrée est fixée au 1er septembre. Bienvenue à tous les étudiants."));
                a.save(announcement("Inscriptions ouvertes", "Administrative",
                    "Les inscriptions pour le semestre 2 sont ouvertes jusqu'à la fin du mois."));
            }
        };
    }

    private Department department(String name, String label, String description) {
        Department dep = new Department();
        dep.setName(name);
        dep.setLabel(label);
        dep.setDescription(description);
        return dep;
    }

    private Announcement announcement(String title, String category, String content) {
        Announcement an = new Announcement();
        an.setTitle(title);
        an.setCategory(category);
        an.setContent(content);
        return an;
    }
}