package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LFU {
    List<Movie> lfuCache;
    Map<Movie, Integer> freq;
    int capacity;
    LFU(int capacity){
        this.capacity=capacity;
        this.lfuCache=new ArrayList<>();
        this.freq=new HashMap<>();
    }

    List<Movie> search(String name,String genre, String title){
        if(name==null && genre== null && title== null){
            return new ArrayList<>();
        }
        List<Movie> res=lfuCache.stream().
                filter(movie ->
            (name==null || name.isEmpty() || movie.name.equalsIgnoreCase(name))  &&
            (title==null || title.isEmpty() || movie.title.equalsIgnoreCase(title)) &&
            (genre==null || genre.isEmpty() || movie.genre.equalsIgnoreCase(genre))
        ).toList();
        return res;
    }

    private void removeFromLFU(){
        int minFreq=Integer.MAX_VALUE;
        Movie movie=null;
        for(Map.Entry<Movie,Integer> entry :freq.entrySet()){
            if(entry.getValue()<minFreq){
                minFreq=entry.getValue();
                movie=entry.getKey();
            }
        }
        freq.remove(movie);
        lfuCache.remove(movie);
    }

    public void update(List<Movie> movies){
        for(Movie movie:movies){
            if(!freq.containsKey(movie)){
                lfuCache.add(movie);
                if(lfuCache.size()>capacity){
                    removeFromLFU();
                }
            }
            freq.put(movie, freq.getOrDefault(movie,0)+1);
        }
    }
    public void printLFUCache(){
        lfuCache.forEach(movie -> System.out.println(movie.name+" from LFU"));
    }
}
