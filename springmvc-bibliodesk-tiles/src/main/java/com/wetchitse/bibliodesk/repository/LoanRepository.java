package com.wetchitse.bibliodesk.repository;

import com.wetchitse.bibliodesk.entity.Loan;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class LoanRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Loan> findAll() {
        return entityManager.createQuery(
                "select l from Loan l order by l.id desc", Loan.class
        ).getResultList();
    }

    public Loan findById(Long id) {
        return entityManager.find(Loan.class, id);
    }

    public void save(Loan loan) {
        if (loan.getId() == null) {
            entityManager.persist(loan);
        } else {
            entityManager.merge(loan);
        }
    }

    public long activeCount() {
        return entityManager.createQuery(
                "select count(l) from Loan l where l.returned = false", Long.class
        ).getSingleResult();
    }

    public long count() {
        return entityManager.createQuery(
                "select count(l) from Loan l", Long.class
        ).getSingleResult();
    }
}
