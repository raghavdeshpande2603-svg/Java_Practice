package com.student.student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class StudentController1 {

@GetMapping("/students")
public Student getStudents() {

    Student student =new Student();

    student.name = "Raghav";
    student.prn = 1012511173;

    return student;
   
}
@PostMapping("/students")
public Student createStudent(@RequestBody Student student ) {
    
    return student;
}

}
