package springWebDz;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {


    @GetMapping("/")
    public String hello(Model model) {
        Home home = new Home("Nikita");
        model.addAttribute("name", home.getName());
        return "greet";
    }



}
