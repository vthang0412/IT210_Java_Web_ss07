package com.session07.controller;

import com.session07.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    private static List<Food> foodList = new ArrayList<>();

    private static final String UPLOAD_PATH = "C:\\Users\\Admin\\Downloads\\IT210_Java_Web\\Session07\\src\\food_upload";

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        List<String> categories = Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
        model.addAttribute("categories", categories);
        return "baitap03";
    }

    @PostMapping("/add")
    public String addFood(@ModelAttribute("food") Food food,
                          @RequestParam("image") MultipartFile file,
                          RedirectAttributes redirectAttributes,
                          Model model) {

        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "baitap03";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá không hợp lệ!");
            return "baitap03";
        }

        try {
            File dir = new File(UPLOAD_PATH);
            if (!dir.exists()) dir.mkdirs();

            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();

            File dest = new File(dir, fileName);
            file.transferTo(dest);

            food.setImageUrl(dest.getAbsolutePath());
            foodList.add(food);

            redirectAttributes.addFlashAttribute("food", food);
            redirectAttributes.addFlashAttribute("message", "Thêm thành công!");

            return "redirect:/merchant/food/detail";

        } catch (IOException e) {
            model.addAttribute("error", "Lỗi upload!");
            return "baitap03";
        }
    }

    @GetMapping("/detail")
    public String showDetail() {
        return "baitap04";
    }
}