package springWebDz2;

import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/user/profile/")
    public String getProfile(Model model) {
        Profile profile = new Profile("Nikita", "nimab007@gmail.com");
        model.addAttribute("profile", profile);

    return "profile-form";
    }

}
