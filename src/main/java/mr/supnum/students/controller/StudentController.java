package mr.supnum.students.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import mr.supnum.students.model.Student;
import mr.supnum.students.repository.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {
@Autowired
private StudentRepository studentRepository;
@GetMapping
public List<Student> getAll() {
return studentRepository.findAll();
}
@PostMapping
public Student create(@RequestBody @Valid Student student) {
return studentRepository.save(student);
}
@GetMapping("/{id}")
public Student getById(@PathVariable Long id) {
return studentRepository.findById(id)
.orElseThrow(() -> new RuntimeException("Student not found"));
}
@DeleteMapping("/{id}")
public void delete(@PathVariable Long id) {
studentRepository.deleteById(id);
}
}