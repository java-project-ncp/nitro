package com.example.nitro.entity.testimonial;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "testimonial_comments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestimonialComment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "testimonial_member_id")
    private TestimonialMember testimonialMember;
}
