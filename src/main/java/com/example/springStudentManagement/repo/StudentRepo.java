
package com.example.springStudentManagement.repo;

import com.example.springStudentManagement.model.Student;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


public interface StudentRepo extends JpaRepository<Student, Integer>{
   
    @Query("SELECT s from Student s WHERE " +
            "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(s.address) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Student> findByKeyword(String keyword);
            
}
