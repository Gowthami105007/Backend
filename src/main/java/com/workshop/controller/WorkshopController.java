package com.workshop.controller;

import com.workshop.model.Workshop;
import com.workshop.service.WorkshopService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workshops")
@CrossOrigin("*")
public class WorkshopController {

    @Autowired
    private WorkshopService service;

    @PostMapping
    public Workshop add(@RequestBody Workshop workshop){
        return service.addWorkshop(workshop);
    }

    @GetMapping
    public List<Workshop> getAll(){
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}