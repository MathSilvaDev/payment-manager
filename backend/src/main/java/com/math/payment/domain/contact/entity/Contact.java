package com.math.payment.domain.contact.entity;

import com.math.payment.domain.entity.BaseEntity;
import com.math.payment.domain.payment.entity.Payment;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "contacts")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Contact extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String phoneNumber;

    @OneToMany(mappedBy = "paidBy", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Payment> paymentsBy = new ArrayList<>();

    @OneToMany(mappedBy = "paidFor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Payment> paymentsFor = new ArrayList<>();

    public Contact(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public void edit(String name, String email, String phoneNumber) {
        this.name = name;
        this.email =  email;
        this.phoneNumber =  phoneNumber;
    }
}
