package com.example.demo.repostory;

import com.example.demo.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepo extends JpaRepository<Car, Long> {
    void findById();
}

