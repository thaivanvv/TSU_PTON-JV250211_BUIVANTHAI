package com.ra.repository.imp;

import com.ra.model.entity.Tasks;
import com.ra.repository.TasksRepository;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class TasksRepositoryImp implements TasksRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Tasks> findAll(int offset, int limit, String searchName) {
        if(searchName != null && !searchName.isEmpty()){
            return em.createQuery("from Tasks where assignee_name like :searchName",Tasks.class).
                    setParameter("searchName","%"+searchName+"%").
                    setMaxResults(limit).
                    setFirstResult(offset).
                    getResultList();
        }

        return em.createQuery("from Tasks",Tasks.class).
                setMaxResults(limit).
                setFirstResult(offset).
                getResultList();
    }

    @Override
    public boolean create(Tasks tasks) {
        try{
            em.persist(tasks);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Tasks tasks) {
        try{
            em.merge(tasks);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        try{
            Tasks tasks = findById(id);
            em.remove(tasks);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Tasks findById(int id) {
        return em.createQuery("from Tasks where task_id = :id",Tasks.class).
                setParameter("id",id).getSingleResult();
    }

    @Override
    public long countTasks(String searchName) {
        if(searchName != null && !searchName.isEmpty()){
           return em.createQuery("select count(t) from Tasks t where assignee_name like :searchName",Long.class)
                    .setParameter("searchName",searchName)
                    .getSingleResult();
        }
        return em.createQuery("select count(t) from Tasks t",Long.class).getSingleResult();
    }
}
