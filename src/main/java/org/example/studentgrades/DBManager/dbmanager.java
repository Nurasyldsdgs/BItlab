package org.example.studentgrades.DBManager;
import org.example.studentgrades.Students.Student;

import java.util.*;

public class dbmanager {
    private static int id = 7;
    private static ArrayList<Student> list = new ArrayList<>();
    static {
        list.add(new Student(1L,"Nurasyl","Zulkharnaev",98,"A+"));
        list.add(new Student(2L,"Saken","Marat",90,"A"));
        list.add(new Student(3L,"Aidyn","Shokparbay",85,"A-"));
        list.add(new Student(4L,"Adil","Zhiymbetov",98,"A+"));
        list.add(new Student(5L,"Janibek","Zhiymbetov",50,"C"));
        list.add(new Student(6L,"Farida","Zhiymbetov",65,"D+"));
        list.add(new Student(7L,"Shadiyar","Ilakhunov",48,"F"));
    }
    public static List<Student> getStudents(){
        return list;
    }
    public static void addStudent(Student student){
        student.setId((long) id);
        id++;
        list.add(student);
    }
}
