package com.jpa.crudDemo;

import com.jpa.crudDemo.dao.StudentDAO;
import com.jpa.crudDemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CrudDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudDemoApplication.class, args);
	}
	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){

		return runner->{
			//createStudent(studentDAO);
			createMultupleStudents(studentDAO);
			//readCreatedStudent(studentDAO);
			//getAllStudents(studentDAO);
			//getStudentsByLastName(studentDAO);
			//updateStudent(studentDAO);
			//deleteStudent(studentDAO);
			//deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		System.out.println("Delete All Students....");

		int numOfDeletedStudents=studentDAO.deleteAll();

		System.out.println("Number Of Deleted Rows..."+numOfDeletedStudents);
	}

	private void deleteStudent(StudentDAO studentDAO) {
		int studentId=5;
		System.out.println("Delete Student.... "+ studentId);
		studentDAO.delete(studentId);
	}

	private void updateStudent(StudentDAO studentDAO) {
		int studentId=1;
		System.out.println("Read Student.... "+studentDAO.findById(studentId));
		Student updatedStudent=studentDAO.findById(studentId);
		updatedStudent.setFirstName("Omar Updated");
		studentDAO.update(updatedStudent);
		System.out.println("Read updated Student.... "+studentDAO.findById(studentId));

	}

	private void getStudentsByLastName(StudentDAO studentDAO) {
		List<Student> Students=studentDAO.findByLastName("student");
		for(Student tempStudent : Students)
		{
			System.out.println(tempStudent);
		}

	}

	private void getAllStudents(StudentDAO studentDAO) {
		List<Student> allStudents=studentDAO.findAll();
		for(Student tempStudent : allStudents)
		{
			System.out.println(tempStudent);
		}
	}

	private void readCreatedStudent(StudentDAO studentDAO) {
		// create the student object
		System.out.println("Creating new student object ...");
		Student tempStudent = new Student("new","student","new@example.com");
		// save the student object
		System.out.println("Saving student object ...");
		studentDAO.save(tempStudent);
		//display id of the saved student
		System.out.println("Saved student id ..."+tempStudent.getId());
		//read Student from DB
		System.out.println("Read Student.... "+studentDAO.findById(tempStudent.getId()));

	}

	private void createMultupleStudents(StudentDAO studentDAO) {
		// create multiple students
		System.out.println("Creating 3 students objects ...");
		Student tempStudent1 = new Student("mohamed","sayed","mohamed@example.com");
		Student tempStudent2 = new Student("yousef","sayed","yousef@example.com");
		Student tempStudent3 = new Student("kamilia","sayed","kamilia@example.com");
		Student tempStudent4 = new Student("omar","sayed","omar@example.com");

		//save objects
		System.out.println("Saving students objects.... ");
		studentDAO.save(tempStudent1);
		studentDAO.save(tempStudent2);
		studentDAO.save(tempStudent3);
		studentDAO.save(tempStudent4);
		//display ids of the saved students
		System.out.println("Saved student id ..."+tempStudent1.getId());
		System.out.println("Saved student id ..."+tempStudent2.getId());
		System.out.println("Saved student id ..."+tempStudent3.getId());
		System.out.println("Saved student id ..."+tempStudent4.getId());
	}

	private void createStudent(StudentDAO studentDAO)
	{
		// create the student object
		System.out.println("Creating new student object ...");
		Student tempStudent = new Student("omar","sayed","omar@example.com");
		// save the student object
		System.out.println("Saving student object ...");
		studentDAO.save(tempStudent);
		//display id of the saved student
		System.out.println("Saved student id ..."+tempStudent.getId());
	}
}
