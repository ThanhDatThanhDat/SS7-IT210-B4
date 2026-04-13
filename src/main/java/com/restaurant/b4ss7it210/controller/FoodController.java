package com.restaurant.b4ss7it210.controller;

import com.restaurant.b4ss7it210.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping
public class FoodController
{
    private static List<Food> foodList = new ArrayList<>();
    private final String UPLOAD_PATH = "C:/RikkeiFood_Temp/";

    @ModelAttribute("categories")
    public List<String> getCategories()
    {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    @GetMapping("/add")
    public String showAddForm(Model model)
    {
        if (!model.containsAttribute("food"))
        {
            model.addAttribute("food", new Food());
        }
        return "food-add";
    }

    @PostMapping("/save")
    public String saveFood(@ModelAttribute("food") Food food,
                           @RequestParam("imageFile") MultipartFile file,
                           RedirectAttributes redirectAttributes)
    {
        if (file.isEmpty() || food.getPrice() < 0)
        {
            redirectAttributes.addFlashAttribute("error", "Dữ liệu không hợp lệ hoặc thiếu ảnh!");
            return "redirect:/merchant/food/add";
        }

        try
        {
            File uploadDir = new File(UPLOAD_PATH);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            // Bài 4: Sinh tên file duy nhất bằng UUID để tránh ghi đè
            String uniqueFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            file.transferTo(new File(UPLOAD_PATH + uniqueFileName));

            food.setImageUrl(UPLOAD_PATH + uniqueFileName);
            foodList.add(food);

            // Truyền thông báo và ID sang trang chi tiết
            redirectAttributes.addFlashAttribute("message", "Thêm món ăn thành công!");
            return "redirect:/merchant/food/detail?id=" + food.getId();
        }
        catch (IOException e)
        {
            redirectAttributes.addFlashAttribute("error", "Lỗi lưu file: " + e.getMessage());
            return "redirect:/merchant/food/add";
        }
    }

    @GetMapping("/detail")
    public String showDetail(@RequestParam("id") String id, Model model)
    {
        Food foundFood = foodList.stream()
                .filter(f -> f.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (foundFood == null) return "redirect:/merchant/food/add";

        model.addAttribute("food", foundFood);
        return "food-detail";
    }
}