package com.yeferson.zoomascotas.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "transferencia")
public class Transferencia {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_salida")
    private LocalDate fechaSalida;

    @ManyToOne
    @JoinColumn(name = "anima_id")
    private  Animal animal;
    @ManyToOne
    @JoinColumn(name = "zoologico_id")
    private  Zoologico zoologico;

    public Transferencia(){}

    public Transferencia(Animal animal, LocalDate fechaSalida, Long id, Zoologico zoologico) {
        this.animal = animal;
        this.fechaSalida = fechaSalida;
        this.id = id;
        this.zoologico = zoologico;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Zoologico getZoologico() {
        return zoologico;
    }

    public void setZoologico(Zoologico zoologico) {
        this.zoologico = zoologico;
    }
}