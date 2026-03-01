package com.example.LibraryManagement.Repository;

import com.example.LibraryManagement.Entity.Books;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class LibraryRepository {

    private final List<Books> list = new ArrayList<>();
    public List<Books> getAll() {
        return list;
    }

        public Books addBook(Books books){
            Books b = new Books();
            b.setId(books.getId());
            b.setName(books.getName());
            b.setIssueDate(books.getIssueDate());
            b.setReturnedDate(books.getReturnedDate());
            b.setIssuedBy(books.getIssuedBy());
            list.add(books);
            return books;
        }

    public Books getById(int id) {
        for (Books books : list) {
            if (books.getId() == id) {
                return books;
            }
        }
        return null;
    }

    public String deleteById(int id) {
        boolean removed = list.removeIf(book -> book.getId() == id);

        if (removed) {
            return "Deleted";
        } else {
            return "Book Not Found";
        }
    }
}
