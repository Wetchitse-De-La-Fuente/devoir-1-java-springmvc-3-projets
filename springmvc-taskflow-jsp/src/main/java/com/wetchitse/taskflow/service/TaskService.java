package com.wetchitse.taskflow.service;

import com.wetchitse.taskflow.entity.Task;
import com.wetchitse.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TaskService {
    private final TaskRepository repo; public TaskService(TaskRepository repo){this.repo=repo;}
    @Transactional(readOnly=true) public List<Task> findAll(){return repo.findAll();}
    @Transactional(readOnly=true) public Task findById(Long id){return repo.findById(id);}
    public void save(Task task){repo.save(task);}
    public void delete(Long id){repo.delete(id);}
    public void changeStatus(Long id,String status){Task t=repo.findById(id);if(t!=null){t.setStatus(status);repo.save(t);}}
    @Transactional(readOnly=true) public long total(){return repo.count();}
    @Transactional(readOnly=true) public long todo(){return repo.countByStatus("A_FAIRE");}
    @Transactional(readOnly=true) public long doing(){return repo.countByStatus("EN_COURS");}
    @Transactional(readOnly=true) public long done(){return repo.countByStatus("TERMINEE");}
}
