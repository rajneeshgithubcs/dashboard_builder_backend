package com.example.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.DashboardLayout;

public interface DashboardRepository
        extends JpaRepository<DashboardLayout, Long> {
}
