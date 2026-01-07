package com.backend.wacdo.dto;


import java.time.LocalDate;


public record AffectationDTO(
        Long id,
        LocalDate debut,
        LocalDate fin
) {
}
