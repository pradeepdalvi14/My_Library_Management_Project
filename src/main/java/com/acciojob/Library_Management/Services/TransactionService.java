package com.acciojob.Library_Management.Services;

import com.acciojob.Library_Management.Entities.Book;
import com.acciojob.Library_Management.Entities.LibraryCard;
import com.acciojob.Library_Management.Entities.Transaction;
import com.acciojob.Library_Management.Enums.TransactionStatus;
import com.acciojob.Library_Management.Repositories.BookRepository;
import com.acciojob.Library_Management.Repositories.CardRepository;
import com.acciojob.Library_Management.Repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class TransactionService {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private CardRepository cardRepository;
    @Autowired
    private TransactionRepository transactionRepository;


    public static final Integer FINE_PER_DAY = 3;

    public static final Integer MAX_NO_OF_ISSUED_BOOKS = 3;
    public String issueBook(Integer bookId, Integer cardId) throws Exception{
        //find book and card from repositories.
        //create transaction object,
        // set the relevent atrribute of transaction object.
        //change the attributes of card and book entity.
        //
//        Book book = bookRepository.findById(bookId).get();
        //LibraryCard card = cardRepository.findById(cardId).get();




        //book and library card should be valid
        Optional<Book> bookOptional = bookRepository.findById(bookId);
        if (bookOptional.isEmpty()){
            throw new Exception("bookId entered is incorrect");
        }
        Book book = bookOptional.get();

        Optional<LibraryCard> optionalLibraryCard = cardRepository.findById(cardId);
        if (optionalLibraryCard.isEmpty()){
            throw new Exception("cardId entered is incorrect");
        }
        LibraryCard card = optionalLibraryCard.get();
        Transaction transaction = new Transaction();

        transaction.setBook(book);
        transaction.setCard(card);
        transaction.setTransactionStatus(TransactionStatus.PENDING);
        //book should not be already issued
        if(book.getIsIssued()){
            transaction.setTransactionStatus(TransactionStatus.FAILURE);
            transactionRepository.save(transaction);
            return "Book is already Issued. ";
        }
        //if the limit of cards has Been exceede
        if(card.getNoOfBooksIssued()>=MAX_NO_OF_ISSUED_BOOKS){
            transaction.setTransactionStatus(TransactionStatus.FAILURE);
            transactionRepository.save(transaction);
            return "Maximum limit of this card has been exceeded.";
        }//To
        //check card has expired or not
//        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//        Date date = new Date();
//        System.out.println(formatter.format(date));
//
//        if(card.getValidity()>)
       Long timeInMsOfCardValidity = card.getValidity().getTime();
       Long currentTimeInMs = System.currentTimeMillis();
        if(currentTimeInMs>timeInMsOfCardValidity){
            transaction.setTransactionStatus(TransactionStatus.FAILURE);
            transactionRepository.save(transaction);
            return "The card has been expired ";
        }

        //happy flow
        transaction.setTransactionStatus(TransactionStatus.ISSUED);
        book.setIsIssued(true);
        card.setNoOfBooksIssued(card.getNoOfBooksIssued()+1);
        cardRepository.save(card);
        bookRepository.save(book);
        transactionRepository.save(transaction);

        return "The transaction has been completed with the transaction id "+ transaction.getTransactionId();

    }

    public String returnBook(Integer bookId, Integer cardId){
        //I need to find the Transaction: with the bookId, cardId and issued status

        Book book = bookRepository.findById(bookId).get();
        LibraryCard card = cardRepository.findById(cardId).get();

        Transaction transaction = transactionRepository.findTransactionByBookAndCardAndTransactionStatus(book,card,TransactionStatus.ISSUED);

        Long timeDiffernceInMs = System.currentTimeMillis() - transaction.getIssueDate().getTime();

        //This time is in MS, we need to convert this to days
        Long days = TimeUnit.DAYS.convert(timeDiffernceInMs,TimeUnit.MILLISECONDS);

        Integer fineAmt = 0;

        if(days>15)
            fineAmt = Math.toIntExact((days-15)*FINE_PER_DAY);

        //Save the transaction
        transaction.setFineAmount(fineAmt);
        transaction.setTransactionStatus(TransactionStatus.COMPLETED);
        transaction.setReturnDate(new Date()); //Automatically set the current Date in the system
        book.setIsIssued(Boolean.FALSE);
        card.setNoOfBooksIssued(card.getNoOfBooksIssued()-1);
        transactionRepository.save(transaction);
        cardRepository.save(card);
        bookRepository.save(book);
        return "book has been returned successfully";


    }

//    public int noOfBooksIssued(noOfBooksDTO request) {
//
//    }
}
