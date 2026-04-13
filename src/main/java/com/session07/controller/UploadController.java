package com.session07.controller;

import com.session07.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;

@Controller
@RequestMapping("/food")
public class UploadController {

    @GetMapping("/upload")
    public String formUpload(Model model){
        model.addAttribute("food", new Food());
        model.addAttribute("categories",
                Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng"));
        return "baitap03";
    }
}