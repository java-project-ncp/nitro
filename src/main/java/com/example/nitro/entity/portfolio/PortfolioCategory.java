package com.example.nitro.entity.portfolio;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "portfolio_category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "portfolioCategory", cascade = CascadeType.ALL)
    private List<PortfolioCategoryImage> portfolioCategoryImages;

}
