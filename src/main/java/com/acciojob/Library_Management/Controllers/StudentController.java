package com.acciojob.Library_Management.Controllers;

import com.acciojob.Library_Management.Entities.Student;
import com.acciojob.Library_Management.Services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;


    @PostMapping("/add")
    public String addStudent(@RequestBody Student student){
        String result = studentService.addStudent(student);
        return result;
    }
    @GetMapping("/getTopperStudent")
    public List<Student> getStudents(@RequestParam("branch")String branch,
                                     @RequestParam("cgpa")double cgpa){
        List<Student> ansList = studentService.findStudents(branch,cgpa);
        return ansList;
    }
    @GetMapping("studentsWithIncompleteTransaction")
    public List<Student> incompleteTransactions(){
        List<Student> studentList = studentService.studentsWithIncompleteTransaction();
        return studentList;
    }
}
