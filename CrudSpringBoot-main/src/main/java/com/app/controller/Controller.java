package com.app.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.model.User;
import com.app.service.Service;

import jakarta.servlet.http.HttpSession;



@org.springframework.stereotype.Controller
public class Controller {



    @Autowired
    private Service service;

    @GetMapping("/")
    public String index(Model model)
    {
        model.addAttribute("user",new User());
        return "index";
    }

    @GetMapping("/showForm")
    public String showEmployeeForm(Model model) {
        model.addAttribute("user", new User());
        return "signUpForm";
    }

    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute("user") User user, Model model) {

        service.saveEmployeeById(user);
        model.addAttribute("msg", "You have registered successfully");
        model.addAttribute("user", user);
        return "user";
    }

    @GetMapping("/showRecords")
public String users(Model model,User user) {
    List<User> userList =service.getAllUsers();
    model.addAttribute("user", userList);
    return "userdetails"; 
}
    

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping("/loginPage")
    public String login(HttpSession session,Model model, User user,@RequestParam String email, @RequestParam String password){
        String result =service.login(email, password);

        session.setAttribute("user", user.getEmail());

        if("admin".equalsIgnoreCase(result))
        {
            model.addAttribute("msg","admin page");
            return "admin";

        } else if ("user".equalsIgnoreCase(result)) {

            model.addAttribute("msg","user page");
            return "user";


        }else {
            model.addAttribute("msg"," invalid id password");
            return "login";
        }

    }

  @PostMapping("/logout")
    public String LogOut(HttpSession session,Model model,User user)
    {
        session.invalidate();
        model.addAttribute("user",user);
        model.addAttribute("msg","Logout successfullly");

        return "login";
    }

}
