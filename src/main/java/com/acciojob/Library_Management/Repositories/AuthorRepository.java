package com.acciojob.Library_Management.Repositories;

import com.acciojob.Library_Management.Entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Integer> {
}
