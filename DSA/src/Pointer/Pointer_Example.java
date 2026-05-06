package Pointer;

import java.util.HashMap;

public class Pointer_Example {
    public static void main(String[] args){
        HashMap<String,Integer> map1 = new HashMap<>();
        HashMap<String,Integer> map2 = new HashMap<>();

        map1.put("value",11);
        map1=map2;//Here the map2 is not referring to the value of map1, it is sharing the memory of map1 so whenever
        //we change the value of map1 (even after initialization) it will be assigned to map2 as well
        map1.put("value",22);
        System.out.println(map1);
        System.out.println(map2);

        /* Example of Garbage Collection
        HashMap<String,Integer> map3 = new HashMap<>();
        map3.put("value",57);
        map3=map2;
        map2=map1;
        //Here for all the map1,2,3 the value will be set to 57 and the map1.put("value",11) or map1.put("value",22)
        //will be sent to Garbage collection by java clean process since we don't have any pointers to access it
         */
    }
}
