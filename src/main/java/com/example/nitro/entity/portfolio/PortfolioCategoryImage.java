package com.example.nitro.entity.portfolio;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "portfolio_category_image")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioCategoryImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_url")
    private String imgUrl;

    @ManyToOne
    @JoinColumn(name = "portfolio_category_id")
    private PortfolioCategory portfolioCategory;

}
