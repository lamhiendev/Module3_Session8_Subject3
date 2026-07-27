package com.github.hienlamdev.bookstore.Controller;

import com.github.hienlamdev.bookstore.Model.DTO.BookCreateDTO;
import com.github.hienlamdev.bookstore.Model.DTO.BookUpdateDTO;
import com.github.hienlamdev.bookstore.Service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/Books")
public class BookController {
    @Autowired
    private BookService bookService;
    @PostMapping
    public ResponseEntity<String> createBook(@ModelAttribute  BookCreateDTO bookCreateDTO) {
        //logic xử lý
        bookService.CreateBook(bookCreateDTO);
        return new ResponseEntity<>("Book created", HttpStatus.CREATED);
    }
    @PatchMapping("update/{id}")
    public ResponseEntity<String> updateBook(@PathVariable Long id,@Valid @RequestBody BookUpdateDTO dto) {
        bookService.UpdateBook(id, dto);
        return new ResponseEntity<>("Book updated", HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<String> getBookById(@PathVariable Long id) {
        bookService.GetBook(id);
        return new ResponseEntity<>("Book found", HttpStatus.OK);
    }
}
