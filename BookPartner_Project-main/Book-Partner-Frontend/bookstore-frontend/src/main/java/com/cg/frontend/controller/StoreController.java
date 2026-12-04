package com.cg.frontend.controller;

import com.cg.frontend.service.StoreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    // List all stores
    @GetMapping
    public String listStores(Model model) {
        model.addAttribute("stores", storeService.getAllStores());
        return "stores/list";
    }

    // Show add-store form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("store", new HashMap<String, Object>());
        return "stores/add";
    }

    // Handle add-store form submission
    @PostMapping("/save")
    public String saveStore(@RequestParam Map<String, Object> store) {
        storeService.createStore(store);
        return "redirect:/stores";
    }

    // Show edit-store form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        model.addAttribute("store", storeService.getStoreById(id));
        return "stores/edit";
    }

    // Handle edit-store form submission
    @PostMapping("/update/{id}")
    public String updateStore(@PathVariable("id") String id, @RequestParam Map<String, Object> store) {
        storeService.updateStore(id, store);
        return "redirect:/stores";
    }

    // Delete store
    @GetMapping("/delete/{id}")
    public String deleteStore(@PathVariable("id") String id) {
        storeService.deleteStore(id);
        return "redirect:/stores";
    }
}