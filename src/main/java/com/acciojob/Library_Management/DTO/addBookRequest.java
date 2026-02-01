package com.acciojob.Library_Management.DTO;

import com.acciojob.Library_Management.Enums.Genre;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Data
public class addBookRequest {

    private String title;

    private Integer noOfPages;
    private Genre genre;
    private Integer price;

    private Integer authorId;
}
