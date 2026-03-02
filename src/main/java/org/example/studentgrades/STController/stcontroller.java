package org.example.studentgrades.STController;
import org.example.studentgrades.DBManager.dbmanager;
import org.example.studentgrades.Students.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
@Controller
public class stcontroller {
    @GetMapping(value = "/")
    public String getMain(Model model){
        model.addAttribute("st" , dbmanager.getStudents());
        return "main";
    }
   @GetMapping(value = "/addStudent")
    public String addStudentPage(){
        return "addStudentPage";
   }
   @PostMapping(value = "/add")
    public String addStudent(Student student){
        dbmanager.addStudent(student);
        return "redirect:/";
   }
}
