package com.example.lostandfound.model;

import lombok.*;
import javax.persistence.*;

@Entity
@Table(name = "items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    @Column(length = 2000)
    private String description;
    private String foundAt;

    @Enumerated(EnumType.STRING)
    private ItemStatus status;

    private String reportedByEmail;
}
