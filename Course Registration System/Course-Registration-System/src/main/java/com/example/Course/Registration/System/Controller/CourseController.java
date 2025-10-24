package com.example.Course.Registration.System.Controller;

import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.model.course;
import com.example.Course.Registration.System.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
//@CrossOrigin(origins="http://localhost:5500")
public class CourseController {
    @Autowired
    CourseService courseService;
    @GetMapping("courses")
    public List<course> availablecourses(){
        return courseService.availablecourses();
    }

    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledStudents(){
        return courseService.enrolledStudents();
    }

    @PostMapping("/courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                               @RequestParam("emailid") String emailid,
                               @RequestParam("coursename") String coursename){
        courseService.enrollCourse(name,emailid,coursename);
        return "Congratulations! "+name+" Enrollment Successful for "+coursename;

    }
}
