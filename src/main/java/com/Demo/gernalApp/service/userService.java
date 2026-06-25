package com.Demo.gernalApp.service;

import com.Demo.gernalApp.entity.User;
import com.Demo.gernalApp.repository.userRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Component
@Slf4j
public class userService {

    @Autowired
    private userRepository userRepository;

    private static final PasswordEncoder PasswordEncoder = new BCryptPasswordEncoder();

//    private final static Logger logger = LoggerFactory.getLogger(userService.class); // use annotation @Slf4j

    public void saveNewUser(User user){
        try{
            if(user.getPassword() != null &&
                    !user.getPassword().startsWith("$2a$")){
                user.setPassword(PasswordEncoder.encode(user.getPassword()));
            }
            user.setRoles(Arrays.asList("USER"));
            userRepository.save(user);
        } catch (Exception e) {
            log.error("Error occured for: {}",user.getUserName(),e);
        }
    }

    public void saveNewAdmin(User user){
        if(user.getPassword() != null &&
                !user.getPassword().startsWith("$2a$")){
            user.setPassword(PasswordEncoder.encode(user.getPassword()));
        }
        user.setRoles(Arrays.asList("USER","ADMIN"));
        userRepository.save(user);
    }

    public void saveUser(User user){
        userRepository.save(user);
    }


    public List<User> getAll(){
        return userRepository.findAll();
    }

    public Optional<User> getEntryById(ObjectId Id){
        return userRepository.findById(Id);
    }

    public boolean deleteEntryById(ObjectId id){
        userRepository.deleteById(id);
        return true;
    }

    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }
}
