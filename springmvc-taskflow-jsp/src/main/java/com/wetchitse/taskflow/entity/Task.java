package com.wetchitse.taskflow.entity;

import org.springframework.format.annotation.DateTimeFormat;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="tasks")
public class Task {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=120) private String title;
    @Column(length=600) private String description;
    @Column(nullable=false, length=20) private String status = "A_FAIRE";
    @Column(nullable=false, length=20) private String priority = "MOYENNE";
    @DateTimeFormat(pattern="yyyy-MM-dd") private LocalDate dueDate;
    public Task(){}
    public Task(String title,String description,String status,String priority,LocalDate dueDate){this.title=title;this.description=description;this.status=status;this.priority=priority;this.dueDate=dueDate;}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public String getPriority(){return priority;} public void setPriority(String v){priority=v;}
    public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate v){dueDate=v;}
}
