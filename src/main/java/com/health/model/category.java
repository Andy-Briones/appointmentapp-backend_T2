package com.health.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data /*gets and set*/
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int id_category;

    @Column(nullable = false, length = 70)
    private String description;

    @Column(nullable = false, length = 70)
    private String name;
}
