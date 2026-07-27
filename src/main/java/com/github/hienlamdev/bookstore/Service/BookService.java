package com.github.hienlamdev.bookstore.Service;

import com.github.hienlamdev.bookstore.Exception.ResourceNotFoundException;
import com.github.hienlamdev.bookstore.Model.DTO.BookCreateDTO;
import com.github.hienlamdev.bookstore.Model.DTO.BookUpdateDTO;
import com.github.hienlamdev.bookstore.Model.Entity.Book;
import com.github.hienlamdev.bookstore.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    private final String UPLOAD_DIR = "D:\\RikkeiStudy-workspace\\Module3_SpringBoot\\JB_IOC_260310_JavaFundamental_Session04\\homework\\BookStore\\uploads";

    public String uploadBook(MultipartFile multipartFile) {
        try {
            String uuidFileName = UUID.randomUUID().toString() + "_" + multipartFile.getOriginalFilename();

            Path path = Paths.get(UPLOAD_DIR + File.separator +uuidFileName);

            Files.createDirectories(path.getParent());

            multipartFile.transferTo(path.toFile());

            return UPLOAD_DIR + File.separator +uuidFileName;
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public Book CreateBook(BookCreateDTO request) {
        Book newBook = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .stock(request.getStock())
                .coverUrl(uploadBook(request.getCoverImage()))
                .build();
        return bookRepository.save(newBook);
    }

    public Book UpdateBook(Long id, BookUpdateDTO dto){
        Book existingBook = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách với ID"));
        existingBook.setStock(dto.getStock());
        return bookRepository.save(existingBook);
    }

    public Book GetBook(Long id){
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sách với ID " + id));
    }
}
