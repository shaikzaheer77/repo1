package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Cars;
import com.example.demo.repository.CarsRepository;

@Service
public class CarsService {

    @Autowired
    private CarsRepository carsRepository;

    public List<Cars> getAllCars() {
        return carsRepository.findAll();
    }

    public Optional<Cars> getCarById(Long id) {
        return carsRepository.findById(id);
    }

    public Cars addCar(Cars car) {
        return carsRepository.save(car);
    }

    public void deleteCar(Long id) {
        carsRepository.deleteById(id);
    }

	public List<Cars> getAll() {
		return carsRepository.findAll();
	}

	public Object getById(Long id) {
	
		return carsRepository.findById(id);
	}

	public Cars save(Cars cars) {
		return carsRepository.save(cars);
	}

	public void delete(Long id) {
		// TODO Auto-generated method stub
		
	}
}
