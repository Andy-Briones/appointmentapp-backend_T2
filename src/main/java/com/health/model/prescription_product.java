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
public class prescription_product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int id_prescription_product;

    @Column(nullable = false)
    private int quantity_prescription;

    @ManyToOne
    @JoinColumn(name = "id_product", nullable = false, foreignKey = @ForeignKey(name = "FK_prescriptionproduct_product"))
    private product product;

    @ManyToOne
    @JoinColumn(name = "id_prescription", nullable = false, foreignKey = @ForeignKey(name = "FK_prescriptionproduct_prescription"))
    private prescription prescription;
}
