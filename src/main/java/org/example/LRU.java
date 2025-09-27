package org.example;

import java.util.ArrayList;
import java.util.List;

public class LRU {
    List<Movie> lruCache;
    int capacity;

    LRU(int capacity){
        this.capacity=capacity;
        this.lruCache=new ArrayList<>();
    }

    List<Movie> search(String name,String genre, String title){
        if(name==null && genre== null && title== null){
            return new ArrayList<>();
        }
        List<Movie> res=lruCache.stream().
                filter(movie ->
                        (name==null || name.isEmpty() || movie.name.equalsIgnoreCase(name))  &&
                                (title==null || title.isEmpty() || movie.title.equalsIgnoreCase(title)) &&
                                (genre==null || genre.isEmpty() || movie.genre.equalsIgnoreCase(genre))
                ).toList();
        return res;
    }

    void update(List<Movie> movies){
        //update the cache
        for(Movie movie1:movies){
            int idx=lruCache.indexOf(movie1);
            if(idx!=-1){
                lruCache.remove(movie1);
            }
            lruCache.addLast(movie1);
            if(lruCache.size()>capacity){
                lruCache.removeFirst();
            }
        }
    }

    void printLRUCache(){
        for(Movie movie: lruCache){
            System.out.println(movie.name+" From LRU");
        }
    }

}
