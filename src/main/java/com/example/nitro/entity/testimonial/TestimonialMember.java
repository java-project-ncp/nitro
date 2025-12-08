package com.example.nitro.entity.testimonial;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "testimonials")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestimonialMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;
    private String description;

    @OneToMany(mappedBy = "testimonialMember", cascade = CascadeType.ALL)
    private List<TestimonialComment> testimonialComments;

}
