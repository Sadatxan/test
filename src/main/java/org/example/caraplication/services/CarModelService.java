package org.example.caraplication.services;

import lombok.RequiredArgsConstructor;
import org.example.caraplication.entity.CarModel;
import org.example.caraplication.repository.CarModelRepostry;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarModelService {
    private final CarModelRepostry carModelRepostry;

    public void saveCarModelrepo(CarModel c){
        carModelRepostry.save(c);
    }

    public List<CarModel> getCarModels(){
        return carModelRepostry.findAll();
    }
}
