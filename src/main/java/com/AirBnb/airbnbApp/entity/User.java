package com.AirBnb.airbnbApp.entity;


import jakarta.persistence.*;
import lombok.Data;


import java.util.Set;

@Entity
@Data
@Table(name ="app_user" )
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Role> roles;


    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;


}
