package com.acciojob.Library_Management.Entities;


import com.acciojob.Library_Management.Enums.CardStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "card_info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LibraryCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cardNo;

    @Enumerated(value = EnumType.STRING)
    private CardStatus cardStatus;

    private int noOfBooksIssued;

    private Date validity;

//    public void setCardStatus(CardStatus cardStatus)
//    {
//        this.cardStatus = cardStatus;
//    }
//
//    public void setNoOfBooksIssued(int i) {
//        this.noOfBooksIssued=i;
//    }
//
//    public void setValidity(Date expiryDate)
//    {
//        this.validity = expiryDate;
//    }
//
//    public int getCardNo() {
//        return this.cardNo;
//    }
//    public void setStudent(Student student) {
//        this.student = student;
//    }
    @JoinColumn //This tells that a new column is adding in the  LB
    @OneToOne
    private Student student;


}
