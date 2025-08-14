package com.cognitech.springbootdemo.service;

import com.cognitech.springbootdemo.errorhandler.StudentException;
import com.cognitech.springbootdemo.model.Student;
import com.cognitech.springbootdemo.repository.StudentRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService
{
    private final StudentRepo studentRepo;

    @Autowired
    public StudentService(StudentRepo studentRepo)
    {
        this.studentRepo = studentRepo;
    }

    //---------------------------------------------------------------------------------------------
    public final List<Student> getStudents()
    {
        return this.studentRepo.findAll();
    }

    //---------------------------------------------------------------------------------------------
    public void addNewStudent(Student student)
    {
        Optional<Student> newStudent = this.studentRepo.findStudentByEmail(student.getEmail());
        if (newStudent.isPresent())
        {
            throw new IllegalArgumentException("Student with email " + student.getEmail() + " already exists.");
        }
        else
        {
            this.studentRepo.save(student);
        }
    }

    //---------------------------------------------------------------------------------------------
    public Student deleteStudent(Long id)
    {
        Optional<Student> student = this.studentRepo.findById(id);
        if (student.isPresent())
        {
            this.studentRepo.deleteById(id);
            return student.get();
        }
        else
        {
            throw new IllegalArgumentException("No student exists for id " + id);
        }
    }

    //---------------------------------------------------------------------------------------------
//    @Transactional
    public Student updateStudent(Student student)
    {
        if (!this.studentRepo.existsById(student.getId()))
        {
            throw new IllegalArgumentException(("No such student"));
        }
        Student newStudent = this.studentRepo.findById(student.getId()).get();
        if (!student.getName().isEmpty())
        {
            newStudent.setName(student.getName());
        }
        if (!student.getEmail().isEmpty())
        {
            newStudent.setEmail(student.getEmail());
        }
        return this.studentRepo.save(newStudent);
    }

    //---------------------------------------------------------------------------------------------
    public Student getStudent(Long id)
    {
        Optional<Student> student = this.studentRepo.findById(id);
        if (student.isPresent())
        {
            return student.get();
        }
        else
        {
            throw new StudentException("No student exists for id " + id);
        }
    }
}
