package org.example.Controller;

import org.example.Model.Students;
import org.example.Service.StudentsCollection;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ControllerPanel {
    @GetMapping
    List<Students> SendData(){
        StudentsCollection collection = new StudentsCollection();
        List<Students> List = collection.getStudents();
        return  List;
    }

    @PostMapping
    public void AddStudents(@RequestBody Students students){
        System.out.println(students);
    }

    @DeleteMapping("{id}")
    public void DeleteStudents(@PathVariable int id){
        System.out.println(id);
    }
}
