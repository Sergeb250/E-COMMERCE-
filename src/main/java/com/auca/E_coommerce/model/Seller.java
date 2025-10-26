package com.auca.E_coommerce.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="sellers")  
public class Seller {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long sellerId;

    @Column(name="seller_name", nullable=false)
    private String sellerName;

    @Column(name="seller_email", nullable=false, unique=true)
    private String sellerEmail;

    @Column(name="seller_phone", nullable=false, unique=true)
    private String sellerPhone;

    @Column(name="seller_address", nullable=false)
    private String sellerAddress;

    @Column(name="seller_password", nullable=false)
    private String sellerPassword;

    @Column(name="seller_store_name", nullable=false)
    private String sellerStoreName;

    @Column(name="seller_store_description", nullable=true)
    private String sellerStoreDescription;

    private String roles="SELLER";

    @OneToMany(mappedBy = "seller")
    private List<orders> orders;

    @OneToMany(mappedBy = "seller")
    private List<Transaction> transactions;
}

