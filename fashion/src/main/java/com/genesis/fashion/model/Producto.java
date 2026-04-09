package com.genesis.fashion.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProducto;
    private String color;
    private String talla;
    private double precio;
    private String categoria;
    private String nombre;
    private int stock;
}
//las entidades (equivalente a entity/ del lab)