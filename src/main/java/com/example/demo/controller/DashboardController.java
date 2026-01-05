package com.example.demo.controller;



import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody String layoutJson) {
        service.saveLayout(layoutJson);
        return ResponseEntity.ok("Dashboard saved successfully");
    }

    @GetMapping("/load")
    public ResponseEntity<String> load() {
        return ResponseEntity.ok(service.loadLatestLayout());
    }
}
