package com.workshop.service;


import com.workshop.model.Workshop;
import com.workshop.repository.WorkshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopService {

    @Autowired
    private WorkshopRepository repository;

    public Workshop addWorkshop(Workshop workshop){
        return repository.save(workshop);
    }

    public List<Workshop> getAll(){
        return repository.findAll();
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}