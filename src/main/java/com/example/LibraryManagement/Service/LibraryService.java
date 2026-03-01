package com.example.LibraryManagement.Service;

import com.example.LibraryManagement.Entity.Books;
import com.example.LibraryManagement.Repository.LibraryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {
   private final LibraryRepository libraryRepository;

    public LibraryService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }

    public List<Books> getAll() {
        return libraryRepository.getAll() ;
    }

    public Books addBook(Books books) {
        return libraryRepository.addBook(books);
    }
    public Books getById(int id){
        return libraryRepository.getById(id);
    }

    public String deleteById(int id) {
        return libraryRepository.deleteById(id);
    }
}
