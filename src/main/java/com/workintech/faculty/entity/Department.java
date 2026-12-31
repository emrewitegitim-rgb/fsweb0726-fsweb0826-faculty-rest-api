package com.workintech.faculty.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="department", schema = "faculty")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Department name can not be blank")
    @Size(min=5, max=100)
    @Column(name="name", nullable = false, unique = true)
    private String name;

    @NotBlank(message="Department code can not be blank")
    @Size(min=5, max=10)
    @Column(name="code", nullable = false, unique = true)
    private String code;

    @Size(min=5, max=255)
    @Column(name="description")
    private String description;

}
