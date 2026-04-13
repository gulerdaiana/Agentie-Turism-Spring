package com.example.agentieturism.controller;

import com.example.agentieturism.dto.TravelPackageDTO;
import com.example.agentieturism.service.TravelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class TravelController {

    @Autowired
    private TravelService service;

    @GetMapping("/list")
    public List<TravelPackageDTO> list() {
        return service.getAll();
    }

    @PostMapping("/add")
    public TravelPackageDTO add(@Valid @RequestBody TravelPackageDTO p) {
        return service.add(p);
    }

    @GetMapping("/search")
    public List<TravelPackageDTO> search(@RequestParam String d) {
        return service.search(d);
    }

    @PostMapping("/book/{id}")
    public String book(@PathVariable String id) {
        return service.book(id);
    }

    @PutMapping("/update/{id}")
    public TravelPackageDTO update(@PathVariable String id, @RequestParam double p) {
        return service.updatePrice(id, p);
    }

    @DeleteMapping("/delete/{id}")
    public void del(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/stats")
    public long stats() {
        return service.countAll();
    }

    @GetMapping("/details/{id}")
    public TravelPackageDTO get(@PathVariable String id) {
        return service.getDetails(id);
    }
}