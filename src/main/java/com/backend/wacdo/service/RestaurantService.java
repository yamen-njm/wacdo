package com.backend.wacdo.service;

import com.backend.wacdo.model.Restaurant;
import com.backend.wacdo.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository repository;

    public List<Restaurant> getAll() {
        return repository.findAll();
    }

    public Optional<Restaurant> getById(Long id) {
        return repository.findById(id);
    }

    public Restaurant create(Restaurant restaurant) {
        return repository.save(restaurant);
    }

    public Restaurant update(Long id, Restaurant restaurant) {
        restaurant.setId(id);
        return repository.save(restaurant);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
