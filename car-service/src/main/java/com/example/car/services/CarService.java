package com.example.car.services;

import com.example.car.entities.Car;
import com.example.car.models.CarResponse;
import com.example.car.models.Client;
import com.example.car.repositories.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
    @Autowired
    private CarRepository carRepository;
    @Autowired
    private RestTemplate restTemplate;

    public List<CarResponse> findAll() {
        List<Car> cars = carRepository.findAll();
        List<CarResponse> carResponses = new ArrayList<>();
        for (Car car : cars) {
            Client client = restTemplate.getForObject("http://SERVICE-CLIENT/api/client/" + car.getClient_id(),
                    Client.class);
            carResponses.add(CarResponse.builder()
                    .id(car.getId())
                    .brand(car.getBrand())
                    .model(car.getModel())
                    .matricule(car.getMatricule())
                    .client(client)
                    .build());
        }
        return carResponses;
    }

    public CarResponse findById(Long id) throws Exception {
        Car car = carRepository.findById(id).orElseThrow(() -> new Exception("Invalid Car ID"));
        Client client = restTemplate.getForObject("http://SERVICE-CLIENT/api/client/" + car.getClient_id(),
                Client.class);
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .model(car.getModel())
                .matricule(car.getMatricule())
                .client(client)
                .build();
    }
}
