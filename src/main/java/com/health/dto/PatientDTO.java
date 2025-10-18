package com.health.dto;

import com.health.model.Patient;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.hateoas.RepresentationModel;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PatientDTO extends RepresentationModel<PatientDTO> {
    private int idPatient;

    @NotNull //obligatorio el atributo
    //@NotBlank // no espacios
    //@NotEmpty // no vacio
    @Size(min = 3, max = 70)
    private String firstName;

    @NotNull
    @Size(min = 3, max = 70)
    private String lastName;

    @NotNull
    private String dni;

    private String address;

    @NotNull
    @Pattern(regexp = "[0-9]+") //solo numeros
    //@Pattern(regexp = "^9\\d{8}$") //para que siempre empiece con 9
    private String phone;

    @Email
    private String email;
}
