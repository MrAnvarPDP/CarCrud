package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class Books {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true) // bir xil nomli kitob saqlash mumkun emas
    private String name;
    private String author;
    private String title;
    private double price;
    private Integer count; // kitoblar soni
    private LocalDateTime createddate = LocalDateTime.now();

}
