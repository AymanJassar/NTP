package com.ayman.NTP.model.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false)
    private UUID id;

    @Column(name = "name" , nullable = false , length = 50)
    private String name;

    @Column(name = "password" , nullable = false , length = 50)
    private String password;

    @Column(name = "role" , nullable = false , length = 20)
    @Enumerated(EnumType.STRING)
    private Roles role;
    @Column(name = "phonenumber" , nullable = false , length = 15)
    private String phoneNumber;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Report> reports;
}
