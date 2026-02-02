package com.example.zoo.service;

import com.example.zoo.model.Zoo;
import com.example.zoo.repository.ZooRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZooService {

    private final ZooRepository repo;

    public ZooService(ZooRepository repo) {
        this.repo = repo;
    }

    public List<Zoo> getAll() {
        return repo.findAll();
    }

    public void add(Zoo zoo) {
        repo.save(zoo);
    }

    public void delete(int id) {
        repo.delete(id);
    }
}
