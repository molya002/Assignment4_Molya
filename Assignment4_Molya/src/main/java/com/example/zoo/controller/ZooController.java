package com.example.zoo.controller;

import com.example.zoo.model.Zoo;
import com.example.zoo.service.ZooService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zoos")
public class ZooController {

    private final ZooService zooService;

    public ZooController(ZooService zooService) {
        this.zooService = zooService;
    }

    @GetMapping
    public List<Zoo> getAllZoos() {
        return zooService.getAll();
    }

    @GetMapping("/{id}")
    public Zoo getZooById(@PathVariable int id) {
        return zooService.getById(id);
    }

    @PostMapping
    public void createZoo(@RequestBody Zoo zoo) {
        zooService.add(zoo);
    }

    @DeleteMapping("/{id}")
    public void deleteZoo(@PathVariable int id) {
        zooService.delete(id);
    }
}
