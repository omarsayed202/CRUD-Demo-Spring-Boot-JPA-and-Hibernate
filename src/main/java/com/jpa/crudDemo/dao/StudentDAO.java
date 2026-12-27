package com.jpa.crudDemo.dao;

import com.jpa.crudDemo.entity.Student;

import java.util.List;

public interface StudentDAO {

     void save(Student theStudent);
     Student findById(int id);
     List<Student>findAll();
     List<Student>findByLastName(String lastName);
     void update(Student updatedStudent);
     void delete(int id);
     int deleteAll();
}
