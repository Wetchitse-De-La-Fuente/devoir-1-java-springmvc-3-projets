package com.wetchitse.stockpilot.repository;

import com.wetchitse.stockpilot.entity.StockMovement;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class MovementRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<StockMovement> findAll() {
        return entityManager.createQuery(
                "select m from StockMovement m order by m.id desc", StockMovement.class
        ).getResultList();
    }

    public void save(StockMovement movement) {
        entityManager.persist(movement);
    }
}
