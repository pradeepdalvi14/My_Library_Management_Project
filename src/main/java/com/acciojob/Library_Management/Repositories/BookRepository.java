package com.acciojob.Library_Management.Repositories;

import com.acciojob.Library_Management.Entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
}
