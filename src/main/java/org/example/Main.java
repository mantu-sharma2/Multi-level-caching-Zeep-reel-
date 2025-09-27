package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Inventory inventory=new Inventory();

        Movie movie=new Movie("1","Avengers","Action", "Marvel");
        inventory.addMovie(movie);
        Movie movie1=new Movie("2","Avatar","fantasy", "Hollywood");
        inventory.addMovie(movie1);
        Movie movie3=new Movie("3","Avengers","Action", "Hollywood");
        inventory.addMovie(movie3);


        User user=new User("manu",20);
        inventory.addUser(user);

        SearchService searchService=new SearchService(inventory,20);

        List<Movie> res1=searchService.searchL1L2L3(user,"avengers", "action", null);

        res1.forEach(movie2 -> System.out.println(movie2.name+" from inventory"));

        searchService.lfu.printLFUCache();
        user.lru.printLRUCache();

        System.out.println("---------------");

        List<Movie> res2=searchService.searchL1L2L3(user,"avengers", "action", null);

        res2.forEach(movie4 -> System.out.println(movie4.name+" from inventory"));

        searchService.lfu.printLFUCache();
        user.lru.printLRUCache();



    }
}