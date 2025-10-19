package com.health.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.health.model.category;
import com.health.model.family;
import com.health.model.laboratory;
import jakarta.persistence.Column;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private int id_product;

    @NotNull(message = "La descripcion no puede ser nula")
    @Size(min = 3, max = 255, message = "La descripcion debe tener entre 3 y 255 caracteres")
    private String description;

    @NotNull(message = "La fecha de vencimiento es obligatoria")
    @Future(message = "La fecha de vencimiento debe ser una fecha futura")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date expired;

    @NotNull(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String name;

    @NotNull(message = "La presentacion es obligatoia")
    @Size(min = 2, max = 100, message = "La presentacion debe tener entre 2 y 100 caracteres")
    private String presentation;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private int stock;

    @NotNull(message = "El precion unitario es obligatorio")
    @Positive(message = "El precio unitario debe ser mayor que 0")
    private int unuit_price;

    @NotNull(message = "La categroia es obligatoia")
    @Positive(message = "La categoria debe tener un ID Válido")
    private int category;

    @NotNull(message = "La familia es obligatoria")
    @Positive(message = "La familia debe tener un ID Válido")
    private int family;

    @NotNull(message = "El laboratorio")
    @Positive(message = "El laboratorio debe tener un ID Válido")
    private int laboratory;
}
