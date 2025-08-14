package com.cognitech.springbootdemo.model;

import com.cognitech.springbootdemo.repository.StudentRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig
{
    @Bean
    //--- will not work if using data.sql
    CommandLineRunner commandLineRunner(StudentRepo repo)
    {
        return args -> {
            Student s1 = new Student("Juliet", LocalDate.of(2006, Month.SEPTEMBER, 7), "juliet@gmail.com");
            Student s2 = new Student("Ayza", LocalDate.of(2006, Month.JUNE, 10), "ayza@gmail.com");

            repo.saveAll(List.of(s1, s2));
        };
    }
}
