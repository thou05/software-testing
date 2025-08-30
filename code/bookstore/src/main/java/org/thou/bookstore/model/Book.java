package org.thou.bookstore.model;

import lombok.*;

import java.io.Serializable;

//@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Book implements Serializable {
    private String isbn;
    private String title;
    private String author;
    private int edition;
    private int publishedYear;

}
