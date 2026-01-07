package com.example.category_manager.controller;

import com.example.category_manager.DTO.DTO;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {


    @GetMapping("/category")
    public DTO GetAll() {
        return new DTO();


    }
    @GetMapping("/category{id}")
    public DTO GetById(@PathVariable Long id){
        return new DTO();
    }


    @PostMapping("/category")
    public DTO Add(@RequestBody DTO dto) {
        return new DTO();

    }
    @DeleteMapping("/category/{id}")
    public DTO Delete(@PathVariable Long id) {
        return new DTO();

    }
}
