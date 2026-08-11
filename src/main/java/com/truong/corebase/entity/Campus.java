package com.truong.corebase.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "campuses")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Campus extends DateAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column
    private String address;

    @Column
    private String note;

    @OneToMany(mappedBy = "campus", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("name ASC")
    @Builder.Default
    private List<CourseClass> courseClass = new ArrayList<>();

    @Transient
    public String getDisplayName() {
        return code + " - " + name;
    }
}
