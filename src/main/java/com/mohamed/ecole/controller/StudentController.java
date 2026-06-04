package com.mohamed.ecole.controller;
import com.mohamed.ecole.entity.Student;
import com.mohamed.ecole.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/students")
public class StudentController {


    private final StudentRepository studentRepository;

    public StudentController(StudentRepository repo) {
        this.studentRepository = repo;
    }



    // Get All Student
    @GetMapping
    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){
        return studentRepository.findById(id).orElse(null);
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public void createStudent(@RequestBody Student student){
        studentRepository.save(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student newStudent){

        Student student = studentRepository.findById(id).orElse(null);

        if(student != null){
            student.setName(newStudent.getName());
            student.setNote(newStudent.getNote());
            student.setBranch(newStudent.getBranch());

            return studentRepository.save(student);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id){

        if(!studentRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
