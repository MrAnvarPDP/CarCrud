package com.example.demo.controller;

import com.example.demo.model.Books;
import com.example.demo.model.BooksDto;
import com.example.demo.model.Result;
import com.example.demo.service.BooksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BooksController {

    @Autowired
    BooksService booksService;

    @GetMapping
    public List<Books> all(){
        return booksService.getall();
    }

    @GetMapping("/{id}")
    public Books byid(@PathVariable Long id){
       return booksService.getbyid(id);
    }

    @PostMapping
    public Result add(BooksDto booksDto){
        Result result = booksService.create(booksDto);
        return result;
    }

    @PutMapping("/{id}")
    public Result edit(@PathVariable Long id, @RequestBody BooksDto booksDto){
        Result result = booksService.update(id, booksDto);
        return result;
    }

    @DeleteMapping("/{id}")
    public Result del(@PathVariable Long id){
        Result result = booksService.delete(id);
        return result;
    }
}
