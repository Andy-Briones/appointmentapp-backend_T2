package com.health.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class specialty {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_specialty;

    @Column(nullable = false, length = 100)
    private String description;

    @Column(nullable = false, length = 70)
    private String name;
}
