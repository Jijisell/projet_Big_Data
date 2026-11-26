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
                d.save(department("Informatique", "Formation en développement, réseaux et intelligence artificielle."));
                d.save(department("Mathématiques", "Algèbre, analyse, statistiques et mathématiques appliquées."));
                d.save(department("Physique", "Physique fondamentale et appliquée, laboratoires de recherche."));
                d.save(department("Économie", "Gestion, finance et économie internationale."));
            }
            if (a.count() == 0) {
                a.save(announcement("Rentrée universitaire", "La rentrée est fixée au 1er septembre. Bienvenue à tous les étudiants."));
                a.save(announcement("Inscriptions ouvertes", "Les inscriptions pour le semestre 2 sont ouvertes jusqu'à la fin du mois."));
            }
        };
    }

    private Department department(String name, String description) {
        Department dep = new Department();
        dep.setName(name);
        dep.setDescription(description);
        return dep;
    }

    private Announcement announcement(String title, String content) {
        Announcement an = new Announcement();
        an.setTitle(title);
        an.setContent(content);
        return an;
    }
}