package org.example.caraplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.caraplication.entity.CarModel;
import org.example.caraplication.services.CarModelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/car_model")
public class CarModelsController {
    private final CarModelService carModelService;

    @GetMapping("/all")
    public List<CarModel> getAll(){
        return carModelService.getCarModels();
    }

    @PostMapping("/save")
    public void saveCarModel(@RequestBody CarModel carModel){
        carModelService.saveCarModelrepo(carModel);
    }
}
