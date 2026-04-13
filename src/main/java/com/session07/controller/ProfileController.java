package com.session07.controller;

import com.session07.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/merchant")
public class ProfileController {

    @GetMapping("/profile")
    public String showForm(Model model) {
        model.addAttribute("profile", new RestaurantProfile());
        return "baitap01";
    }

    @PostMapping("/update-profile")
    public String updateProfile(RestaurantProfile profile) {
        System.out.println("Tên quán: " + profile.getName());
        System.out.println("Phone: " + profile.getPhone());
        System.out.println("Active: " + profile.isActive());
        return "success";
    }
}
