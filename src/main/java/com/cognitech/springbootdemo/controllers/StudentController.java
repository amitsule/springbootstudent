package com.cognitech.springbootdemo.controllers;

import com.cognitech.springbootdemo.errorhandler.StudentErrorResponse;
import com.cognitech.springbootdemo.errorhandler.StudentException;
import com.cognitech.springbootdemo.model.Student;
import com.cognitech.springbootdemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/student")
public class StudentController
{
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    //---------------------------------------------------------------------------------------------
    @GetMapping
    public List<Student> getStudents()
    {
        return this.studentService.getStudents();
    }

    //---------------------------------------------------------------------------------------------
    @GetMapping(path = "{id}")
    public Student getStudent(@PathVariable Long id)
    {
        return this.studentService.getStudent(id);
    }

    //---------------------------------------------------------------------------------------------
    @PostMapping
    public void registerStudent(@RequestBody Student student)
    {
        this.studentService.addNewStudent(student);
    }

    //---------------------------------------------------------------------------------------------
    @DeleteMapping(path = "{id}")
    public Student deleteStudent(@PathVariable Long id)
    {
        return this.studentService.deleteStudent(id);
    }

    //---------------------------------------------------------------------------------------------
    @PutMapping
    public Student updateStudent(@RequestBody Student student)
    {
        return this.studentService.updateStudent(student);
    }
}
