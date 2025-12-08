package com.example.nitro.entity.team;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "team_member_positions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamMemberPosition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // bir is(one) bir cox nefere(many)  aid ola biler
    // meselen dizayner = 1isci, 2isci.. ve s.

    @OneToMany(mappedBy = "teamMemberPosition", cascade = CascadeType.ALL)  //one = olduqu class(esas class) | many ise diger class a baqlanir
    private List<TeamMember> teamMember; //coxlu isler var deye

    // Qeyd: esas classa @JoinColum verilmir

}
