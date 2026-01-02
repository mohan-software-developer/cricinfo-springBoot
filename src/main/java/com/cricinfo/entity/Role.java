package com.cricinfo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    @Id
    private Long id;  // Not auto-generated because your table doesn't use AUTO_INCREMENT

    @Column(name = "role_name", nullable = false, unique = true)
    private String roleName;
}
