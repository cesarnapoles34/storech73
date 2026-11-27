package org.generation.apich73.model;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity//Hibernate
@Table(name="products")// Tabla en la DB

// El mnodelo: se definen los datos con los que vamos a trabajar
public class Product {
    @Id // Clave Primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Mysql genere el ID
    //. 1 Atributos

        private Long id;
        private String name;
        private String description;
        @Column(precision = 12, scale = 2)//DECIMAL(12,2)
        private BigDecimal price;
        private Integer stock;
        private String imageUrl;

    //. 2 Constructores
    //Constructor vacio
        public  Product(){

    //Constructor normal
        }
         public Product(Long id, String name, String description, BigDecimal price, Integer stock, String imageUrl) {
                this.id = id;
                this.name = name;
                this.description = description;
                this.price = price;
                this.stock = stock;
                this.imageUrl = imageUrl;
            }
    //. 3 Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }



}
