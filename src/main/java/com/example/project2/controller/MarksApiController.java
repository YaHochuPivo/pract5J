package com.example.project2.controller;

import com.example.project2.model.Marks;
import com.example.project2.service.MarksService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/marks")
public class MarksApiController {

    private final MarksService service;

    public MarksApiController(MarksService service) { this.service = service; }

    @GetMapping
    public List<Marks> all() { return service.findAllMarks(); }

    @GetMapping("/{id}")
    public Marks one(@PathVariable Long id) { return service.findMarksbyId(id); }

    @PostMapping
    public Marks create(@RequestBody Marks d) { return service.createMarks(d); }

    @PutMapping("/{id}")
    public Marks update(@PathVariable Long id, @RequestBody Marks d) { d.setId(id); return service.updateMarks(d); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.deleteMarks(id); }
}


