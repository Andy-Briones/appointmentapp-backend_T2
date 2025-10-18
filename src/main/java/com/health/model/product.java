package com.health.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data /*gets and set*/
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int id_product;

    @Column(nullable = false, length = 70)
    private String description;

    @Column(nullable = false)
    private Date expired;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, length = 70)
    private String presentation;

    @Column(nullable = false)
    private int stock;

    @Column(nullable = false)
    private int unuit_price;

    @ManyToOne
    @JoinColumn(name = "id_category", nullable = false, foreignKey = @ForeignKey(name = "FK_product_category"))
    private category category;

    @ManyToOne
    @JoinColumn(name = "id_family", nullable = false, foreignKey = @ForeignKey(name = "FK_product_family"))
    private family family;

    @ManyToOne
    @JoinColumn(name = "id_laboratory", nullable = false, foreignKey = @ForeignKey(name = "FK_product_laboratory"))
    private laboratory laboratory;
}
