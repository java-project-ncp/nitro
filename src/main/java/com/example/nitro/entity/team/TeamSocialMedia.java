package com.example.nitro.entity.team;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "team_social_media")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamSocialMedia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String platform;
    public String icon;
    @Column(name = "platform_url")
    private String platformUrl;

    // bir cox sosyal medya, bir istifadecide ola biler

    @ManyToOne
    @JoinColumn(name = "team_member_id")
    private TeamMember teamMember;

}
