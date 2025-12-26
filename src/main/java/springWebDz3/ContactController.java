package springWebDz3;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@AllArgsConstructor
@Controller
public class ContactController {

    private final Validation validation;



    @GetMapping("/")
    public String getForm(Model model) {
        Contact contact = new Contact();
        model.addAttribute("contact", contact);
        return "contact";
    }

    @PostMapping("/contact/submit")
    public String submit(@ModelAttribute Contact contact, Model model) {
        if (validation.isValide(contact)) {
            System.out.println(contact);
            return "success";
        }

        model.addAttribute("contact", contact);
        return "contact";
    }


}
