package com.Demo.gernalApp.Controller;

import com.Demo.gernalApp.apiResponse.weatherResponse;
import com.Demo.gernalApp.entity.User;
import com.Demo.gernalApp.repository.userRepository;
import com.Demo.gernalApp.service.userService;
import com.Demo.gernalApp.service.weatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.ResourceUrlProvider;

@RestController
@RequestMapping("/_user")
public class UserController {

    @Autowired
    private userService userService;
    @Autowired
    private ResourceUrlProvider resourceUrlProvider;
    @Autowired
    private userRepository userRepository;

    @Autowired
    private weatherService weatherService;

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userInDB = userService.findByUserName(userName);
            userInDB.setUserName(user.getUserName());
            userInDB.setPassword(user.getPassword());
            userService.saveNewUser(userInDB);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<?> getUserName(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        weatherResponse weatherResponse = weatherService.getWeather("Mumbai");
        String greeting = "";
        if(weatherResponse != null){
            greeting = " Today's weather looks like " + weatherResponse.getCurrent().getFeelslike() + "°C";
        }
        return new ResponseEntity<>("Hi " + authentication.getName() + greeting,HttpStatus.OK);
    }
}
