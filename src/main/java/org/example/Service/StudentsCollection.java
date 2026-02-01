package org.example.Service;

import org.example.Model.Students;

import java.util.Arrays;
import java.util.List;

public class StudentsCollection {
    public List<Students> getStudents(){
        return Arrays.asList(
                new Students(1,"Dulan",23,"Monaragala"),
                new Students(2,"Tharuka",25,"Ella"),
                new Students(3,"Hashara",26,"Hungama")
        );
    }
}
