package com.cg.frontend.controller;

import com.cg.frontend.dto.StoreDTO;
import com.cg.frontend.service.StoreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping
    public String listStores(Model model) {
        model.addAttribute("stores", storeService.getAllStores());
        return "stores/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("store", new StoreDTO());
        return "stores/add";
    }

    @PostMapping("/save")
    public String saveStore(@ModelAttribute("store") StoreDTO store) {
        storeService.createStore(store);
        return "redirect:/stores";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        model.addAttribute("store", storeService.getStoreById(id));
        return "stores/edit";
    }

    @PostMapping("/update/{id}")
    public String updateStore(@PathVariable("id") String id, @ModelAttribute("store") StoreDTO store) {
        storeService.updateStore(id, store);
        return "redirect:/stores";
    }
}