package com.example.shop.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(name = "UserName")
    private String username;
    @Column(name = "Passsword")
    private String password;
    @Column(name = "Roles")
    private String roles;
}