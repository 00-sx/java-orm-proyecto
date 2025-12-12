// Team.java
package com.sportbemy.exe.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "teams")
@Data
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private User trainer;

    private String logo;

    private Integer status;

    @OneToMany(mappedBy = "team")
    private List<User> players;

    @OneToMany(mappedBy = "team")
    private List<Training> trainings;
}
