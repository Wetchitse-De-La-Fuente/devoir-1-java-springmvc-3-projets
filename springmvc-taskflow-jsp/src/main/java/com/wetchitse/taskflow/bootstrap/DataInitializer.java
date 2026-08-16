package com.wetchitse.taskflow.bootstrap;

import com.wetchitse.taskflow.entity.Task;
import com.wetchitse.taskflow.service.TaskService;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;
import java.time.LocalDate;

@Component
public class DataInitializer {
    private final TaskService service; public DataInitializer(TaskService service){this.service=service;}
    @PostConstruct public void init(){
        if(service.total()==0){
            service.save(new Task("Finaliser le README","Ajouter les captures et la procédure d'installation","EN_COURS","HAUTE",LocalDate.now().plusDays(2)));
            service.save(new Task("Créer le schéma MySQL","Vérifier la connexion Hibernate","TERMINEE","HAUTE",LocalDate.now().minusDays(1)));
            service.save(new Task("Préparer la démonstration","Tester création, modification et suppression","A_FAIRE","MOYENNE",LocalDate.now().plusDays(4)));
            service.save(new Task("Nettoyer le CSS","Uniformiser les cartes et les badges","A_FAIRE","BASSE",LocalDate.now().plusDays(6)));
        }
    }
}
