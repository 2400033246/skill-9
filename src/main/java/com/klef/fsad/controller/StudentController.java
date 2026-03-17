package com.klef.fsad.controller;



import org.springframework.web.bind.annotation.*;

import com.klef.fsad.dto.Studentclass;
import com.klef.fsad.exception.InvalidInputException;
import com.klef.fsad.exception.StudentNotFoundException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Studentclass getStudent(@PathVariable String id){

        int studentId;

        try{
            studentId = Integer.parseInt(id);
        }
        catch(NumberFormatException e){
            throw new InvalidInputException("Student ID must be a number");
        }

        if(studentId <= 0){
            throw new InvalidInputException("Student ID must be positive");
        }

        if(studentId != 101){
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return new Studentclass(101,"Rishi","CSE");
    }
}
