package mr.supnum.students.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mr.supnum.students.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
