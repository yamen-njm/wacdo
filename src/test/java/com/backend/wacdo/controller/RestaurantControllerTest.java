package com.backend.wacdo.controller;

import com.backend.wacdo.model.Restaurant;
import com.backend.wacdo.service.RestaurantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RestaurantController.class)
public class RestaurantControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RestaurantService service;

    private ObjectMapper objectMapper;
    private Restaurant restaurant;

    @BeforeEach
    public void setup() {
        objectMapper = new ObjectMapper();
        restaurant = new Restaurant();
        restaurant.setId(1L);
        restaurant.setNom("Le Petit Bistro");
        restaurant.setAdresse("123 Rue de Paris");
    }

    @Test
    public void testGetAll() throws Exception {
        Restaurant restaurant2 = new Restaurant();
        restaurant2.setId(2L);
        restaurant2.setNom("La Grande Brasserie");
        restaurant2.setAdresse("456 Avenue Lyon");

        List<Restaurant> restaurants = Arrays.asList(restaurant, restaurant2);
        when(service.getAll()).thenReturn(restaurants);

        mockMvc.perform(get("/api/restaurants"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(service, times(1)).getAll();
    }

    @Test
    public void testGetById() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(restaurant));

        mockMvc.perform(get("/api/restaurants/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nom").value("Le Petit Bistro"));

        verify(service, times(1)).getById(1L);
    }

    @Test
    public void testGetByIdNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/restaurants/99"))
                .andExpect(status().isNotFound());

        verify(service, times(1)).getById(99L);
    }

    @Test
    public void testCreate() throws Exception {
        when(service.create(any(Restaurant.class))).thenReturn(restaurant);

        mockMvc.perform(post("/api/restaurants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(restaurant)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));

        verify(service, times(1)).create(any(Restaurant.class));
    }

    @Test
    public void testUpdate() throws Exception {
        Restaurant updatedRestaurant = new Restaurant();
        updatedRestaurant.setId(1L);
        updatedRestaurant.setNom("Le Petit Bistro Moderne");
        updatedRestaurant.setAdresse("123 Rue de Paris");

        when(service.getById(1L)).thenReturn(Optional.of(restaurant));
        when(service.update(eq(1L), any(Restaurant.class))).thenReturn(updatedRestaurant);

        mockMvc.perform(put("/api/restaurants/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedRestaurant)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Le Petit Bistro Moderne"));

        verify(service, times(1)).update(eq(1L), any(Restaurant.class));
    }

    @Test
    public void testUpdateNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/restaurants/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(restaurant)))
                .andExpect(status().isNotFound());

        verify(service, times(0)).update(any(), any());
    }

    @Test
    public void testDelete() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(restaurant));
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/restaurants/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).delete(1L);
    }

    @Test
    public void testDeleteNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(delete("/api/restaurants/99"))
                .andExpect(status().isNotFound());

        verify(service, times(0)).delete(any());
    }
}
