package org.example;

import lombok.extern.apachecommons.CommonsLog;

import java.util.ArrayList;
import java.util.List;


public class Inventory {
    List<Movie> movies=new ArrayList<>();
    List<User> users=new ArrayList<>();

    void addMovie(Movie movie){
        movies.add(movie);
    }

    void addUser(User user){
        users.add(user);
    }

    List<Movie> search(String name,String genre, String title){
        List<Movie> res=movies.stream().
                filter(movie ->
                        (name==null || name.isEmpty() || movie.name.equalsIgnoreCase(name))  &&
                                (title==null || title.isEmpty() || movie.title.equalsIgnoreCase(title)) &&
                                (genre==null || genre.isEmpty() || movie.genre.equalsIgnoreCase(genre))
                ).toList();
        return res;
    }
}
