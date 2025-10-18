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
public class laboratory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int id_laboratory;

    @Column(nullable = false, length = 70)
    private String address;

    @Column(nullable = false, length = 70)
    private String eamil;

    @Column(nullable = false, length = 70)
    private String name;

    @Column(nullable = false, length = 70)
    private String phone;
}
