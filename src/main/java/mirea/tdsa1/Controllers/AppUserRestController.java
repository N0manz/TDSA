package mirea.tdsa1.Controllers;

import mirea.tdsa1.DTO.AppUserDTO;
import mirea.tdsa1.Models.AppUser;
import mirea.tdsa1.Services.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AppUserRestController {

    private final AppUserService appUserService;

    @Autowired
    public AppUserRestController(AppUserService appUserService){
        this.appUserService = appUserService;
    }

    @PostMapping
    public AppUserDTO createUser(@RequestBody AppUser user) {

        boolean isAdult = user.getAge() >= 18;

        return new AppUserDTO(
                user.getId(),
                user.getName(),
                user.getAge(),
                isAdult
        );
    }


}

