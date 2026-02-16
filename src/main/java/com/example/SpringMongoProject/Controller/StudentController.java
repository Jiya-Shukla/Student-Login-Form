package com.example.SpringMongoProject.Controller;

import com.example.SpringMongoProject.Entity.Student;
import com.example.SpringMongoProject.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/student")
public class StudentController {


    @Autowired
    private StudentService studentService;

    @PostMapping( "/save")
    public String saveStudent(@RequestBody Student student)
    {


        studentService.saveorUpdate(student);
        return student.get_id();
    }

    @GetMapping("/getAll")
    private Iterable<Student>getStudents() {

        return studentService.listAll();
    }


    @PutMapping("/edit/{id}")
    private Student update(@RequestBody Student student , @PathVariable(name="id")String _id )
    {

        student.set_id(_id);
        studentService.saveorUpdate(student);
        return student;
    }

    @DeleteMapping("/delete/{id}")
    private void deleteStudent(@PathVariable("id") String _id)
    {

     studentService.deleteStudent(_id);
    }

    @RequestMapping("/search/{id}")
    private Student getStudents(@PathVariable(name="id")String studentid){

        return studentService.getStudentByID( studentid);
    }

}
