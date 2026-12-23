package com.shopping.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shopping.model.Item;
import com.shopping.service.ItemService;

@CrossOrigin(origins = "${app.cors.allowed-origin:http://localhost:4200}")
@RestController
public class ItemController {
    @Autowired
    private ItemService itemService;

    @GetMapping("/item")
    public List<Item> getItems() {
        return itemService.viewAllItems();
    }

    @PostMapping("/additem")
    public void addItem(@RequestBody Item item) {
        itemService.addItem(item);
    }
}
