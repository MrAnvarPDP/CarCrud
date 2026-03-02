package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class BooksDto {

    private String name;
    private String author;
    private String title;
    private double price;
    private Integer count;
}
