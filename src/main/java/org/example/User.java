package org.example;

public class User {
    String name;
    int age;
    LRU lru;

    User(String name, int age){
        this.name=name;
        this.age=age;
        this.lru=new LRU(5);
    }

}
