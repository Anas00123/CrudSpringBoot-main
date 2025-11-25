package com.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.app.model.User;
import com.app.repo.UserRepository;

@org.springframework.stereotype.Service
public class ServiceImplementation implements Service {
    @Autowired
    private UserRepository userRepository;

  public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getEmployeeById(int id) {
        Optional<User> optional = userRepository.findById(id);
        User user = null;
        if (optional.isPresent()) {
            user = optional.get();
        } else {
            throw new RuntimeException(" User not found for id :: " + id);
        }
        return user;
        
    }
    public void saveEmployeeById(User user) {
        userRepository.save(user);
    }

    @Override
    public String login(String email, String password) {

        Optional<User>  finduser= userRepository.findByEmail(email);
        if(finduser.isPresent())
        {
            User user=finduser.get();
            if (password.equals(user.getPassword()))
            {
                int roleid=user.getRole().getRoleid();
                if(roleid==1)
                {
                    return "admin";
                }else if (roleid==2)
                {
                    return "user";
                }else {
                    return "user not found";
                }
            }else {
                return "record not found";
            }


        }else {
            return "record not found";
        }
    }



    public void deleteEmployeeById(int id) {
        userRepository.deleteById(id);
    }




}
