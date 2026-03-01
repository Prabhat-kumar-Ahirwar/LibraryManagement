package com.example.LibraryManagement.Controller;

import com.example.LibraryManagement.Entity.Books;
import com.example.LibraryManagement.Service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/library")
public class LibraryController {
    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }
    @GetMapping("/all")
    public List<Books> getAllBooks(){
        return libraryService.getAll();
    }
    @PostMapping("/add")
    public Books addBook(@RequestBody Books books){
        return libraryService.addBook(books);
    }
    @GetMapping("{id}")
    public Books getById(@PathVariable int id){
        return libraryService.getById(id);
    }
    @DeleteMapping("{id}")
    public String deleteByid(@PathVariable int id){
        return libraryService.deleteById(id);
    }
}
