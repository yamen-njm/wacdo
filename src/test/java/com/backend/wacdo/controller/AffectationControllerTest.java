package com.backend.wacdo.controller;

import com.backend.wacdo.dto.AffectationDTO;
import com.backend.wacdo.model.Affectation;
import com.backend.wacdo.service.AffectationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AffectationController.class)
public class AffectationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AffectationService service;

    private ObjectMapper objectMapper;
    private List<AffectationDTO> affectationDTOList;
    private Affectation affectation;

    @BeforeEach
    public void setup() {
         affectationDTOList = List.of(
                new AffectationDTO(
                1L,
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 12, 31)
        ),
        new AffectationDTO(
                2L,
                LocalDate.of(2024, 2, 1),
                LocalDate.of(2024, 11, 30)
        ));

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
        affectation = new Affectation();
        affectation.setId(1L);
    }

    @Test
    public void testGetAll() throws Exception {
       when(service.getAllAffectationsDTO()).thenReturn(affectationDTOList);
        mockMvc.perform(get("/api/affectations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

       verify(service, times(1)).getAllAffectationsDTO();
    }

    @Test
    public void testGetById() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(affectation));

        mockMvc.perform(get("/api/affectations/1"))
                .andExpect(status().isOk());

        verify(service, times(1)).getById(1L);
    }

    @Test
    public void testGetByIdNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/affectations/99"))
                .andExpect(status().isNotFound());

        verify(service, times(1)).getById(99L);
    }

    @Test
    public void testCreate() throws Exception {
        when(service.create(any(Affectation.class))).thenReturn(affectation);

        mockMvc.perform(post("/api/affectations")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(affectation)))
                .andExpect(status().isCreated());

        verify(service, times(1)).create(any(Affectation.class));
    }

    @Test
    public void testUpdate() throws Exception {
        Affectation updatedAffectation = Affectation.builder()
                .id(1L).
                debut(LocalDate.of(2025,1,1)).build();
        when(service.getById(1L)).thenReturn(Optional.of(affectation));
        when(service.update(eq(1L), any(Affectation.class))).thenReturn(updatedAffectation);

        mockMvc.perform(put("/api/affectations/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedAffectation)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.debut").value("2025-01-01"));

        verify(service, times(1)).update(eq(1L), any(Affectation.class));
    }

    @Test
    public void testUpdateNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/affectations/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(affectation)))
                .andExpect(status().isNotFound());

        verify(service, times(0)).update(any(), any());
    }

    @Test
    public void testDelete() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(affectation));
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/affectations/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).delete(1L);
    }

    @Test
    public void testDeleteNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(delete("/api/affectations/99"))
                .andExpect(status().isNotFound());

        verify(service, times(0)).delete(any());
    }
}
