package com.jpa.crudDemo.dao;

import com.jpa.crudDemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO {
    //define field for entity manager
    private EntityManager entityManager;
    //inject entity manager using constructor injection
    @Autowired
    public StudentDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    //implement save method
    @Override
    @Transactional
    public void save(Student theStudent) {
    entityManager.persist(theStudent);
    }
    @Override
    public Student findById(int id) {
       return entityManager.find(Student.class,id);
    }
    @Override
    public List<Student> findAll() {
       TypedQuery<Student> results =entityManager.createQuery("from Student",Student.class);
        return results.getResultList();
    }

    @Override
    public List<Student> findByLastName(String lastName) {
        TypedQuery<Student> results =entityManager.createQuery("from Student where lastName=:lastName",Student.class);
        results.setParameter("lastName",lastName);
        return results.getResultList();
    }

    @Override
    @Transactional
    public void update(Student updatedStudent) {
        entityManager.merge(updatedStudent);
    }

    @Override
    @Transactional
    public void delete(int id) {
    Student student=entityManager.find(Student.class,id);
    entityManager.remove(student);
    }

    @Override
    @Transactional
    public int deleteAll() {
        int numOfRowsDeleted=entityManager.createQuery("Delete From Student").executeUpdate();

        return numOfRowsDeleted;
    }

}
