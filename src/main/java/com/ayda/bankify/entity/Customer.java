package com.ayda.bankify.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false,unique = true)
    private String nationalId;

    @Column(nullable = false,unique = true)
    private String email;

    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Account> accounts = new ArrayList<>();


    @PrePersist
    public void prePersist ()
    {
        System.out.println("Creating new Customer: " + fullName +"Creation Date is :" + LocalDateTime.now());
    }

    @PostLoad
    public void postLoad ()
    {
        System.out.println("Customer loaded from DB: " + fullName);
    }
}
