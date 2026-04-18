package com.example.demo.controller;

import com.example.demo.model.Promotion;
import com.example.demo.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class PromotionController {

    private final PromotionService service;

    public PromotionController(PromotionService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/promotions";
    }

    // Danh sách
    @GetMapping("/promotions")
    public String list(Model model) {
        model.addAttribute("list", service.findAll());
        return "list";
    }

    // Mở form thêm mới
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "create";
    }

    // Lưu mới
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Promotion p,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) return "create";

        if (p.getStartDate().isBefore(LocalDate.now())) {
            model.addAttribute("dateError", "Thời gian bắt đầu phải lớn hơn thời gian hiện tại");
            return "create";
        }
        if (!p.getEndDate().isAfter(p.getStartDate())) {
            model.addAttribute("dateError", "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
            return "create";
        }

        service.save(p);
        model.addAttribute("success", "Thêm khuyến mãi thành công!");
        model.addAttribute("promotion", new Promotion());
        return "create";
    }

    // Mở form sửa
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("promotion", service.findById(id));
        model.addAttribute("isEdit", true);
        return "create";
    }

    // Cập nhật
    @PostMapping("/update")
    public String update(@Valid @ModelAttribute Promotion p,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "create";
        }
        if (p.getStartDate().isBefore(LocalDate.now())) {
            model.addAttribute("dateError", "Thời gian bắt đầu phải lớn hơn thời gian hiện tại");
            model.addAttribute("isEdit", true);
            return "create";
        }
        if (!p.getEndDate().isAfter(p.getStartDate())) {
            model.addAttribute("dateError", "Thời gian kết thúc phải lớn hơn thời gian bắt đầu ít nhất 1 ngày");
            model.addAttribute("isEdit", true);
            return "create";
        }
        service.save(p);
        return "redirect:/promotions";
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/promotions";
    }

    // Tìm kiếm
    @GetMapping("/search")
    public String search(
            @RequestParam(required = false) Double discount,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
            Model model) {
        model.addAttribute("list", service.search(discount, startDate, endDate));
        model.addAttribute("discount", discount);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "list";
    }
}