package com.wetchitse.taskflow.repository;

import com.wetchitse.taskflow.entity.Task;
import org.springframework.stereotype.Repository;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class TaskRepository {
    @PersistenceContext private EntityManager em;
    public List<Task> findAll(){ return em.createQuery("select t from Task t order by t.id desc",Task.class).getResultList(); }
    public Task findById(Long id){ return em.find(Task.class,id); }
    public void save(Task task){ if(task.getId()==null) em.persist(task); else em.merge(task); }
    public void delete(Long id){ Task t=findById(id); if(t!=null) em.remove(t); }
    public long count(){ return em.createQuery("select count(t) from Task t",Long.class).getSingleResult(); }
    public long countByStatus(String status){ return em.createQuery("select count(t) from Task t where t.status=:s",Long.class).setParameter("s",status).getSingleResult(); }
}
