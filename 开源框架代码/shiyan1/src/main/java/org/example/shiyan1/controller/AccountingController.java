package org.example.shiyan1.controller;


import org.example.shiyan1.entity.AccountCategory;
import org.example.shiyan1.entity.AccountRecord;
import org.example.shiyan1.service.AccountingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/accounting")
public class AccountingController {

    @Autowired
    private AccountingService accountingService;

    // 账目分类操作
    @GetMapping("/categories")
    public String getCategories(Model model) {
        List<AccountCategory> categories = accountingService.getAllCategories();
        model.addAttribute("categories", categories);
        return "categories";
    }

    @PostMapping("/categories")
    public String addCategory(@ModelAttribute AccountCategory category) {
        accountingService.addCategory(category);
        return "redirect:/accounting/categories";
    }

    @GetMapping("/categories/{id}/edit")
    public String editCategory(@PathVariable int id, Model model) {
        AccountCategory category = accountingService.getCategoryById(id);
        model.addAttribute("category", category);
        return "editCategory";
    }

    @PostMapping("/categories/{id}/edit")
    public String updateCategory(@PathVariable int id, @ModelAttribute AccountCategory category) {
        category.setId(id);
        accountingService.updateCategory(category);
        return "redirect:/accounting/categories";
    }

    @GetMapping("/categories/{id}/delete")
    public String deleteCategory(@PathVariable int id) {
        accountingService.deleteCategory(id);
        return "redirect:/accounting/categories";
    }

    // 记账记录操作
    @GetMapping("/records")
    public String getRecords(Model model) {
        List<AccountRecord> records = accountingService.getAllRecords();
        model.addAttribute("records", records);
        return "records";
    }

    @PostMapping("/records")
    public String addRecord(@ModelAttribute AccountRecord record) {
        accountingService.addRecord(record);
        return "redirect:/accounting/records";
    }

    @GetMapping("/records/{id}/edit")
    public String editRecord(@PathVariable int id, Model model) {
        AccountRecord record = accountingService.getRecordById(id);
        model.addAttribute("record", record);
        return "editRecord";
    }

    @PostMapping("/records/{id}/edit")
    public String updateRecord(@PathVariable int id, @ModelAttribute AccountRecord record) {
        record.setId(id);
        accountingService.updateRecord(record);
        return "redirect:/accounting/records";
    }

    @GetMapping("/records/{id}/delete")
    public String deleteRecord(@PathVariable int id) {
        accountingService.deleteRecord(id);
        return "redirect:/accounting/records";
    }
}