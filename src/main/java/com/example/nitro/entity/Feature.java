package com.example.nitro.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "features") // Her zaman cem
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor // All olmalidir
public class Feature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_url")
    private String imgUrl;

    private String title;
    private String subTitle;
    private String description;


}
