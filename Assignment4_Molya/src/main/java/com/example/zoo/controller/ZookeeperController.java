package com.example.zoo.controller;

import com.example.zoo.model.Zookeeper;
import com.example.zoo.service.ZookeeperService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zookeepers")
public class ZookeeperController {

    private final ZookeeperService zookeeperService;

    public ZookeeperController(ZookeeperService zookeeperService) {
        this.zookeeperService = zookeeperService;
    }

    @GetMapping
    public List<Zookeeper> getAllZookeepers() {
        return zookeeperService.getAll();
    }

    @GetMapping("/{id}")
    public Zookeeper getZookeeperById(@PathVariable int id) {
        return zookeeperService.getById(id);
    }

    @PostMapping
    public void createZookeeper(@RequestBody Zookeeper zookeeper) {
        zookeeperService.add(zookeeper);
    }

    @DeleteMapping("/{id}")
    public void deleteZookeeper(@PathVariable int id) {
        zookeeperService.delete(id);
    }
}
