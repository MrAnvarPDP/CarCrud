package com.example.demo.service;

import com.example.demo.model.Books;
import com.example.demo.model.BooksDto;
import com.example.demo.model.Result;
import com.example.demo.repostory.BooksRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BooksService {
    @Autowired
    BooksRepo booksRepo;

    //create
    public Result create(BooksDto booksDto){
        Books books = new Books();
        books.setName(booksDto.getName());
        books.setTitle(booksDto.getTitle());
        books.setAuthor(booksDto.getAuthor());
        books.setPrice(booksDto.getPrice());
        books.setCount(booksDto.getCount());
        booksRepo.save(books);
        return new Result("Saqlandi", true);
    }

    //read
    public List<Books> getall(){
        List<Books> list = booksRepo.findAll();
        return list;
    }

    //read by id
    public Books getbyid(Long id){
        Optional<Books> booksOptional = booksRepo.findById(id);
        return  booksOptional.get();
    }

    //update
    public Result update(Long id, BooksDto booksDto){
        Optional<Books> optionalBooks = booksRepo.findById(id);
        if (optionalBooks.isPresent()){

            Books books = optionalBooks.get();

            books.setName(booksDto.getName());
            books.setTitle(booksDto.getTitle());
            books.setAuthor(booksDto.getAuthor());
            books.setPrice(booksDto.getPrice());
            books.setCount(booksDto.getCount());
            booksRepo.save(books);
            return new Result("O'zgartirildi", true);
        }
        return new Result("Id topilmadi", false);
    }

    //delete
    public Result delete(Long id){
        booksRepo.deleteById(id);
        return new Result("Deleted",true);
    }
}
