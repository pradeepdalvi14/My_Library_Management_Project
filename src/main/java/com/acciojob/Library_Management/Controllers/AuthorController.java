package com.acciojob.Library_Management.Controllers;

import com.acciojob.Library_Management.Entities.Author;
import com.acciojob.Library_Management.Entities.Book;
import com.acciojob.Library_Management.Services.AuthorService;
import com.acciojob.Library_Management.Services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;
//    @Autowired

    @PostMapping("/add")
    public String addAuthor(@RequestBody Author author){
        String result = authorService.addAuthor(author);
        return result;
    }
    @GetMapping("/getAuthorWithMaxBooks")
    public Author getAuthor(){
        Author ansAuthor = authorService.getAuthorWithMaxBooks();
        return ansAuthor;
    }

}
