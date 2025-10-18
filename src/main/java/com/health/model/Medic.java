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
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Medic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int idMedic;

    @Column(nullable = false, length = 70)
    private String firstname;

    @Column(nullable = false, length = 70)
    private String lastname;

    @Column(nullable = false, length = 12)
    private String cmp;

    @Column(length = 250)
    private String photoURL;

    @ManyToOne
    @JoinColumn(name = "id_specialty", nullable = false, foreignKey = @ForeignKey(name = "FK_medic_specialty"))
    private specialty specialty;
}