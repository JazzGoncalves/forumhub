package com.jazz.domain.user;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="app_users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AppUser {

    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=100)
    private String login;

    @Column(name="senha_hash", nullable=false, length=255)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=50)
    private UserRole role;
}
