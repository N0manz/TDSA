package mirea.tdsa1.Controllers;

import mirea.tdsa1.Services.AppUserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
public class AppUserController {
    private final AppUserService appUserService;

    public AppUserController(AppUserService appUserService){
        this.appUserService = appUserService;
    }

    @GetMapping("/hello")
    public String sayHello(Model model){
        return "index";
    }

    @GetMapping("/calculate/{num1}/{num2}")
    public String calculate(Model model,
                            @PathVariable int num1,
                            @PathVariable int num2){
        model.addAttribute("ans", num1 + num2);
        return "ans";
    }
}

