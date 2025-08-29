package p1;

import addto.AddDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.AddService;

@Controller
public class MainController{
    @PostMapping("/add1")
    public String f1(@RequestParam String num1, @RequestParam String num2, ModelMap x){
        try{
            AddDTO ob1= new AddDTO();
            ob1.setNum1(Integer.parseInt(num1));
            ob1.setNum2(Integer.parseInt(num2));
            AddService ob2= new AddService();
            ob2.getadd(ob1);

            x.addAttribute("ob",ob1);


        } catch (Exception e) {
            x.addAttribute("msg",e.getMessage());

        }
        return "add";
    }

    @GetMapping("/one")
    public String f2(){
        System.out.println("hello");
        return "add";
    }

    @GetMapping("/two")
    public String f3(ModelMap mp){
        try{
            mp.addAttribute("list", new studentDAO().getallstudents());
        } catch (Exception e) {
            mp.addAttribute("msg",e.getMessage());
        }
        return "showstudents";
    }
    @GetMapping("/three")
    public String f4(@RequestParam String studentid, @RequestParam String fname,@RequestParam String lname, @RequestParam String dob,ModelMap mp){

        return "showstudents";
    }
    @GetMapping("/four")
    public String f5(ModelMap mp){

        return "showstudents";
    }

}
