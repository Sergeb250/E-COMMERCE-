package com.auca.E_coommerce.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long productId;
    @Column(name = "product_name", nullable = false)    

    private String productName;
    @Column(name = "product_price", nullable = false)
    private double productPrice;
    @Column(name = "product_description", nullable = false)
    private String productDescription;
    @ManyToOne
    @Column(name = "category_id", nullable = false)
    private category category;

   




    
}
