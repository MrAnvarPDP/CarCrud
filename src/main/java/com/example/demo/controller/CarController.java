package com.example.demo.controller;

import com.example.demo.dto.CarDto;
import com.example.demo.model.Car;
import com.example.demo.model.Result;
import com.example.demo.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/car")
public class CarController {

    @Autowired
    CarService carService;

    @PostMapping
    public Result add(@RequestBody CarDto carDto){
        Result result = carService.create(carDto);
        return result;
    }

    @GetMapping("/{id}")
    public Car byid(@PathVariable Long id){
        Car serviceByid = carService.getByid(id);
        return serviceByid;
    }

    @GetMapping
    public List<Car> all(){
       return carService.getAll();
    }

}
