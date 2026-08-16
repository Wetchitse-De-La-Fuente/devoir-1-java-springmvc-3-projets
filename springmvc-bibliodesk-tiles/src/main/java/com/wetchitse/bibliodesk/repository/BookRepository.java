package com.wetchitse.bibliodesk.repository;

import com.wetchitse.bibliodesk.entity.Book;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class BookRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Book> findAll() {
        return entityManager.createQuery(
                "select b from Book b order by b.title", Book.class
        ).getResultList();
    }

    public Book findById(Long id) {
        return entityManager.find(Book.class, id);
    }

    public void save(Book book) {
        if (book.getId() == null) {
            entityManager.persist(book);
        } else {
            entityManager.merge(book);
        }
    }

    public void delete(Long id) {
        Book book = findById(id);
        if (book != null) {
            entityManager.remove(book);
        }
    }

    public long count() {
        return entityManager.createQuery(
                "select count(b) from Book b", Long.class
        ).getSingleResult();
    }

    public long available() {
        return entityManager.createQuery(
                "select coalesce(sum(b.availableCopies), 0) from Book b", Long.class
        ).getSingleResult();
    }
}
