package org.example;

import java.util.List;

public class SearchService {
    LFU lfu;
    Inventory inventory;
    SearchService(Inventory inventory, int size){
        this.inventory=inventory;
        this.lfu=new LFU(size);
    }
    List<Movie> searchL1L2L3(User user,String name, String genre, String title){
        List<Movie> res1=user.lru.search(name,genre,title);
        if(res1.isEmpty()) {
            System.out.println("L1 Failed ");
        }else{
            System.out.println("result from L1 ");
            user.lru.update(res1);
            return res1;
        }
        List<Movie> res2=lfu.search(name,genre,title);
        if(res2.isEmpty()){
            System.out.println("L2 failed");
        }else{
            System.out.println("result from L2 ");
            user.lru.update(res2);
            lfu.update(res2);
            return res2;
        }

        List<Movie> res3=inventory.search(name,genre,title);
        if(res3.isEmpty()){
            System.out.println("L3 failed");
        }else{
            System.out.println("result from inventory");
            user.lru.update(res3);
            lfu.update(res3);
        }

        return res3;
    }
}
