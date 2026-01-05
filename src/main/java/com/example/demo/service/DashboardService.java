package com.example.demo.service;



import org.springframework.stereotype.Service;
import com.example.demo.model.DashboardLayout;
import com.example.demo.repository.DashboardRepository;

@Service
public class DashboardService {

    private final DashboardRepository repository;

    public DashboardService(DashboardRepository repository) {
        this.repository = repository;
    }

    public void saveLayout(String json) {
        DashboardLayout layout = new DashboardLayout();
        layout.setLayoutJson(json);
        repository.save(layout);
    }

    public String loadLatestLayout() {
        return repository.findAll()
                .stream()
                .reduce((first, second) -> second)
                .map(DashboardLayout::getLayoutJson)
                .orElse("{}");
    }
}
