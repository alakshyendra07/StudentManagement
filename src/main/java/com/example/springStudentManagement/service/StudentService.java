package com.example.springStudentManagement.service;
import com.example.springStudentManagement.dto.StudentRequest;
import com.example.springStudentManagement.model.Course;
import com.example.springStudentManagement.model.Student;
import com.example.springStudentManagement.repo.CourseRepo;
import com.example.springStudentManagement.repo.StudentRepo;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class StudentService {
    @Autowired
    private StudentRepo repo;
    @Autowired
    private CourseRepo courseRepo;
    
    private Student mapToEntity(StudentRequest studentRequest) {
        Student student = new Student();
        student.setName(studentRequest.getName());
        student.setAge(studentRequest.getAge());
        student.setAddress(studentRequest.getAddress());
        
//        Course course = new Course();
//        course.setCourseId(studentRequest.getCourseId());
//        course.setCourseName(studentRequest.getCourseName());

        Course course = courseRepo.findById(studentRequest.getCourseId()).orElse(null);
        
        if(course != null){
                
           List<Student> students =  course.getStudents();
            students.add(student);
            course.setStudents(students);
            courseRepo.save(course);
        }
        
        student.setCourse(course);
        return student;
    }
    
//    private StudentRequest mapToDto(Student student) {
//        return new StudentRequest(student.getName(), student.getAge(), student.getAddress(),);
//    }
    
    public Student saveStudent(StudentRequest studentRequest) {
        Student student = mapToEntity(studentRequest);
        return repo.save(student);
    }
    public List<Student> getAllStudents() {
        return repo.findAll();
    }
    public Student getStudent(int rollNo) {
        Optional<Student> optional = repo.findById(rollNo);
        return optional.orElse(null);
    }
    
    public Student updateStudent(int rollNo , StudentRequest studentRequest){
        
        Student student = repo.findById(rollNo).orElseThrow(null);
        
        if(student != null){
                 student.setName(studentRequest.getName());
             student.setAddress(studentRequest.getAddress());
             student.setAge(studentRequest.getAge());

             return repo.save(student);

        }

        return null;
    }
    
    public List<Student> searchByKeyword(String keyword) {
        List<Student> students = repo.findByKeyword(keyword);
        return students;
    }
    

    public void deleteStudent(int rollNo) {
        repo.deleteById(rollNo);
    }
}