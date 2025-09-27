package org.example;

import lombok.AllArgsConstructor;


public class Movie {
    String movieId;
    String name;
    String genre;
    String title;
    Movie(String id,String name,String genre, String title){
        this.movieId=id;
        this.name=name;
        this.genre=genre;
        this.title=title;
    }
}
