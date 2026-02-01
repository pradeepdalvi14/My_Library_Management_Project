package com.acciojob.Library_Management.Repositories;

import com.acciojob.Library_Management.Entities.Book;
import com.acciojob.Library_Management.Entities.LibraryCard;
import com.acciojob.Library_Management.Entities.Transaction;
import com.acciojob.Library_Management.Enums.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction,Integer> {

    Transaction findTransactionByBookAndCardAndTransactionStatus(Book book, LibraryCard card, TransactionStatus transactionStatus);

    @Query(nativeQuery = true,value = "select * from transaction where transactionStatus:=status")
    List<Transaction> findAllTransactionsByTransactionsStatus(String status);
}
