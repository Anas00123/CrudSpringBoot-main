package com.app.service;



import java.util.List;

import com.app.model.User;
@org.springframework.stereotype.Service
public interface Service {
  
    User getEmployeeById(int id);
    void saveEmployeeById(User user);
    String login(String email, String password);
    List<User>getAllUsers();
    void deleteEmployeeById(int id);

}
