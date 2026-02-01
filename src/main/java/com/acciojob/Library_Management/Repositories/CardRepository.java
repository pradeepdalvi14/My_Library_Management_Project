package com.acciojob.Library_Management.Repositories;

import com.acciojob.Library_Management.Entities.LibraryCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<LibraryCard,Integer> {

}
