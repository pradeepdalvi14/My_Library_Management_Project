package com.acciojob.Library_Management.Repositories;

import com.acciojob.Library_Management.Entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    //List<Student> findAllByBranch(String branch);

    //select * from student where emailId = :(emailId) and cgpa > (:cgpa)
    List<Student>  findStudentByBranchAndCgpaGreaterThan(String branch, double cgpa);

}
