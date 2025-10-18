package com.health.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data /*gets and set*/
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class consult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private int id_consult;

    @Column(nullable = false)
    private Date consult_date;

    @Column(nullable = false)
    private String num_consult;

    @ManyToOne
    @JoinColumn(name = "idMedic", nullable = false, foreignKey = @ForeignKey(name = "FK_consult_medic"))
    private Medic medic;

    @ManyToOne
    @JoinColumn(name = "idPatient", nullable = false, foreignKey = @ForeignKey(name = "FK_consult_patient"))
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false, foreignKey = @ForeignKey(name = "FK_consult_user"))
    private user user;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "consult_exam",
            joinColumns = @JoinColumn(name = "id_consult", referencedColumnName = "id_consult"),
            inverseJoinColumns = @JoinColumn(name = "idExam", referencedColumnName = "idExam")
    )
    private List<Exam> exams;
}
