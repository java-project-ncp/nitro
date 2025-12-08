package com.example.nitro.entity.team;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "team_members")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_url")
    private String imgUrl;

    private String name;

    @ManyToOne // esas class baqlanir
    @JoinColumn(name = "team_member_position_id")
    private TeamMemberPosition teamMemberPosition;

    @OneToMany(mappedBy = "teamMember", cascade = CascadeType.ALL) // bir iscinin bir cox hesabi ola biler || mappendBy = birlesdiri
    private List<TeamSocialMedia> teamSocialMedia; // coxluu


}

