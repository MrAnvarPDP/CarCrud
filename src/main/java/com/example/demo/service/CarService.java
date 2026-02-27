package com.example.demo.service;

import com.example.demo.dto.CarDto;
import com.example.demo.model.Car;
import com.example.demo.model.Result;
import com.example.demo.repostory.CarRepo;
import org.apache.tomcat.util.digester.RuleSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {
    @Autowired
    CarRepo carRepo;

    //CRUD

    //create
    public Result create(CarDto carDto){

        Car car = new Car();
        car.setName(carDto.getName());
        car.setModel(carDto.getModel());
        car.setPrice(carDto.getPrice());
        car.setColor(carDto.getColor());
        carRepo.save(car);

        return new Result("Saqlandi" , true);
    }

    //read
    public Car getByid(Long id){
        Optional<Car> carOptional = carRepo.findById(id);
        return carOptional.get();
    }

    //read
    public List<Car> getAll(){
        List<Car> carList = carRepo.findAll();
        return carList;
    }

    //update
    public Result update(Long id, CarDto carDto) {
        Optional<Car> optional = carRepo.findById(id);
        if (optional.isPresent()) {
            Car car = optional.get();
            car.setName(carDto.getName());
            car.setModel(carDto.getModel());
            car.setPrice(carDto.getPrice());
            car.setColor(carDto.getColor());
            carRepo.save(car);

            return new Result("O'zgartiirlidi", true);
        }
        return new Result("Id topilmadi",false);
    }

    //delete
    public Result delete (Long id) {
        carRepo.deleteById(id);
        return new Result("deleted",true);
    }


}
