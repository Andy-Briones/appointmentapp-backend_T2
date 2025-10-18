package com.health.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaboratoryDTO {
    private int id_laboratory;

    @NotNull(message = "La direccion no puede estar vacia")
    @Size(min = 5, max = 255, message = "la direccion debe tener entre 5 y 255 caracteres")
    private String address;

    @NotNull(message = "El correo no pude estar vacio")
    @Email(message = "Debe ser un correo válido")
    private String eamil;

    @NotNull(message = "El nombre no puede estar vacio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String name;

    @NotNull(message = "El numero de telefono no puede estar vacio")
    @Pattern(regexp = "^[0-9]{9}$", message = "El numero de telefono debe contener solo digitos y 9 caracteres")
    private String phone;
}
