package com.acciojob.Library_Management.Services;

import com.acciojob.Library_Management.DTO.addBookRequest;
import com.acciojob.Library_Management.Entities.Author;
import com.acciojob.Library_Management.Entities.Book;
import com.acciojob.Library_Management.Exceptions.InvalidPageCountException;
import com.acciojob.Library_Management.Repositories.AuthorRepository;
import com.acciojob.Library_Management.Repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

//    public String addBook(Book book) throws Exception{
//        if(book.getNoOfPages()<=0){
//            throw new InvalidPageCountException("Page count entered is incorrect");
//        }
//        book.setIsIssued(Boolean.FALSE);
//        bookRepository.save(book);
//        return "Book has been added to the Db.";
//    }


    public String addBook(addBookRequest book) throws Exception{
        if(book.getNoOfPages()<=0){
            throw new InvalidPageCountException("Page count entered is incorrect");
        }
        Book newBook = new Book();
        newBook.setTitle(book.getTitle());
        newBook.setGenre(book.getGenre());
        newBook.setPrice(book.getPrice());
        newBook.setNoOfPages(book.getNoOfPages());
        Author auth = authorRepository.findById(book.getAuthorId()).get();
        newBook.setAuthor(auth);
        newBook.setIsIssued(Boolean.FALSE);
        bookRepository.save(newBook);
        return "Book has been added to the Db.";
    }

    //now no need to associate book and author
    public String associateBookAndAuthor(Integer bookId, Integer authorId) throws Exception{
        Optional<Book> bookOptional = bookRepository.findById(bookId);
        if(bookOptional.isEmpty()){
            //Throw an exception that book is not found.
            throw new Exception("BookId entered is incorrect");
        }
        Book book = bookOptional.get();
       // Book book = bookRepository.findById(bookId).get();
        Optional<Author> authorOptional = authorRepository.findById(authorId);
        if (authorOptional.isEmpty()){
            //throw exception
            throw new Exception("AuthorId entered is incorrect");
        }
        Author author = authorOptional.get();
        //Author author = authorRepository.findById(authorId).get();
         book.setAuthor(author);
         author.setNoOfBooks(author.getNoOfBooks()+1);
         bookRepository.save(book);
         authorRepository.save(author);
         return "Book and Author have been associated";
    }
    public List<Book> findBookByAuthor(Integer authorId){
        List<Book> allBooks = bookRepository.findAll();
        List<Book> ansList = new ArrayList<>();
        for(Book book:allBooks){
            if(book.getAuthor().getAuthorId().equals(authorId)){
                ansList.add(book);
            }
        }
        return ansList;
    }
}
