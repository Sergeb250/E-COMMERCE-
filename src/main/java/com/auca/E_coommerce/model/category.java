package com.auca.E_coommerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "categories")

public class category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long categoryId;
    @Column(name = "category_name", nullable = false)
    private String categoryName;
    @Column(name = "category_description", nullable = false)
    private String categoryDescription;
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)

    private product product;
    
}
