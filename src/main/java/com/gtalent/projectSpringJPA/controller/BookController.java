package com.gtalent.projectSpringJPA.controller;

import com.gtalent.projectSpringJPA.model.Book;
import com.gtalent.projectSpringJPA.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class BookController {

    @Autowired
    BookRepository bookRepository;

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAll(@RequestParam(required = false)String title){
        try{
            List<Book> books = new ArrayList<>();
            if (title == null) {
                bookRepository.findAll().forEach(books::add);
            }else{
                // TBD
            }
            if (books.isEmpty()){
                //return new ResponseEntity<>(HttpStatus.NO_CONTENT);
                return ResponseEntity.noContent().build();
            }
            //return new ResponseEntity<>(books, HttpStatus.OK);
            return ResponseEntity.ok().build();
        }catch (Exception e){
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookByid(@PathVariable("id") int id){
        Optional<Book> book = bookRepository.findById(id);
        try {
            if (book.isPresent()) {
                return new ResponseEntity<>(book.get(), HttpStatus.OK);
            }else {
                //return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                return ResponseEntity.notFound().build();
            }
        }catch (Exception e){
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/books")
    public ResponseEntity<String> createBook(@RequestBody Book book){
        try{
            bookRepository.save(new Book(book.getId(), book.getTitle(), book.getDescription()));
            //return new ResponseEntity<>(HttpStatus.OK);
            return ResponseEntity.ok().build();
        }catch (Exception e){
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.internalServerError().build();
        }

    }

    @PutMapping("/books/{id}")
    public ResponseEntity<String> updateBook(@PathVariable("id")int id, @RequestBody Book book){
        try{
            Optional<Book> b = bookRepository.findById(id);
            if(b.isPresent()){
                Book savebook = b.get();
                savebook.setTitle(book.getTitle());
                savebook.setDescription(book.getDescription());

                bookRepository.save(savebook);
                //return new ResponseEntity<>(HttpStatus.OK);
                return ResponseEntity.ok().build();
            }else {
                //return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                return ResponseEntity.notFound().build();
            }
        }catch (Exception e){
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable("id") int id){
        try{
            bookRepository.deleteById(id);
            //return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            return ResponseEntity.noContent().build();
        }catch (Exception e){
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/books")
    public ResponseEntity<String> deleteAllBooks(){
        try{
            bookRepository.deleteAll();
            // return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            return ResponseEntity.noContent().build();
        }catch (Exception e){
            //return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            return ResponseEntity.internalServerError().build();
        }
    }


}
