package mr.supnum.students.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mr.supnum.students.model.Course;
import mr.supnum.students.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
List<Student> findByName(String name);


}