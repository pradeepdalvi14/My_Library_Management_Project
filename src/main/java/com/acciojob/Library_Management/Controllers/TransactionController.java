package com.acciojob.Library_Management.Controllers;

import com.acciojob.Library_Management.DTO.noOfBooksDto;
import com.acciojob.Library_Management.Services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PutMapping("issueBook")
    public String issueBook(@RequestParam("cardId")Integer cardId,
                            @RequestParam("bookId")Integer bookId){
        try {
            String result = transactionService.issueBook(bookId,cardId);
            return result;
        }catch (Exception e){
            return e.getMessage();
        }
    }


    @PutMapping("returnBook")
    public String returnBook(@RequestParam("cardId")Integer cardId,
                             @RequestParam("bookId")Integer bookId){
        String result = transactionService.returnBook(bookId,cardId);
        return result;
    }

}
