package com.acciojob.Library_Management.Services;

import com.acciojob.Library_Management.Entities.Student;
import com.acciojob.Library_Management.Entities.Transaction;
import com.acciojob.Library_Management.Repositories.StudentRepository;
import com.acciojob.Library_Management.Repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TransactionRepository transactionRepository;
    public String addStudent(Student student){
        studentRepository.save(student);
        return "Student has been saved to the DB";
    }
    public List<Student> findStudents(String branch,double cgpa){
        List<Student> students = studentRepository.findStudentByBranchAndCgpaGreaterThan(branch, cgpa);
        return students;

    }

    public List<Student> studentsWithIncompleteTransaction(){
        String status = "ISSUED";
        List<Transaction> transactiontList = transactionRepository.findAllTransactionsByTransactionsStatus(status);
        List<Student> studentList = new ArrayList<>();
        for(Transaction transaction:transactiontList){
            studentList.add(transaction.getCard().getStudent());
        }
        return studentList;
    }

}
