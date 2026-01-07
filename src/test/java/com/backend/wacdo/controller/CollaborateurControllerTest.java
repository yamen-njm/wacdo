package com.backend.wacdo.controller;

import com.backend.wacdo.model.Collaborateur;
import com.backend.wacdo.service.CollaborateurService;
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

@WebMvcTest(CollaborateurController.class)
public class CollaborateurControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CollaborateurService service;

    private ObjectMapper objectMapper;
    private Collaborateur collaborateur;

    @BeforeEach
    public void setup() {
        objectMapper = new ObjectMapper();
        collaborateur = new Collaborateur();
        collaborateur.setId(1L);
        collaborateur.setNom("Dupont");
        collaborateur.setPrenom("Jean");
    }

    @Test
    public void testGetAll() throws Exception {
        Collaborateur collaborateur2 = new Collaborateur();
        collaborateur2.setId(2L);
        collaborateur2.setNom("Martin");
        collaborateur2.setPrenom("Marie");

        List<Collaborateur> collaborateurs = Arrays.asList(collaborateur, collaborateur2);
        when(service.getAll()).thenReturn(collaborateurs);

        mockMvc.perform(get("/api/collaborateurs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[0].nom").value("Dupont"))
                .andExpect(jsonPath("$[1].nom").value("Martin"));


        verify(service, times(1)).getAll();
    }

    @Test
    public void testGetById() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(collaborateur));

        mockMvc.perform(get("/api/collaborateurs/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nom").value("Dupont"));

        verify(service, times(1)).getById(1L);
    }

    @Test
    public void testGetByIdNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/collaborateurs/99"))
                .andExpect(status().isNotFound());

        verify(service, times(1)).getById(99L);
    }

    @Test
    public void testCreate() throws Exception {
        when(service.create(any(Collaborateur.class))).thenReturn(collaborateur);

        mockMvc.perform(post("/api/collaborateurs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(collaborateur)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));

        verify(service, times(1)).create(any(Collaborateur.class));
    }

    @Test
    public void testUpdate() throws Exception {
        Collaborateur updatedCollaborateur = new Collaborateur();
        updatedCollaborateur.setId(1L);
        updatedCollaborateur.setNom("Dupont");
        updatedCollaborateur.setPrenom("Jacques");

        when(service.getById(1L)).thenReturn(Optional.of(collaborateur));
        when(service.update(eq(1L), any(Collaborateur.class))).thenReturn(updatedCollaborateur);

        mockMvc.perform(put("/api/collaborateurs/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCollaborateur)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.prenom").value("Jacques"));

        verify(service, times(1)).update(eq(1L), any(Collaborateur.class));
    }

    @Test
    public void testUpdateNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/collaborateurs/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(collaborateur)))
                .andExpect(status().isNotFound());

        verify(service, times(0)).update(any(), any());
    }

    @Test
    public void testDelete() throws Exception {
        when(service.getById(1L)).thenReturn(Optional.of(collaborateur));
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/collaborateurs/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).delete(1L);
    }

    @Test
    public void testDeleteNotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(delete("/api/collaborateurs/99"))
                .andExpect(status().isNotFound());

        verify(service, times(0)).delete(any());
    }
}
