

package com.mycompany.arrraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrrayList {

    public static void main(String[] args) {
        // Array initialization
        String[] friendsArray = new String[]{"john", "chris", "luka", "eric"};
        
        // ArrayList initialization
        ArrayList<String> friendsArrayList = new ArrayList<>(Arrays.asList("tonny", "kenny", "daniel", "hafiz"));
        
        // Get element
        System.out.println(friendsArray[1]);
        System.out.println(friendsArrayList.get(1));
          
        // Get size
        System.out.println(friendsArray.length);
        System.out.println(friendsArrayList.size());
        
        // Add an element to ArrayList
        // you can,t do  this with Arrays 
        friendsArrayList.add("mitch");
        System.out.println(friendsArrayList.get(4));
        
        // Set an element
        friendsArray[0] = "carl";
        System.out. println(friendsArray[0]);
        friendsArrayList.set(0, "carl");
        System.out.println(friendsArrayList.get(0));
        
        // Remove an element from ArrayList
        // can,t do this with arrays 
        friendsArrayList.remove("chris  "); // Assuming you want to remove "chris  "
        System.out.println(friendsArrayList.get(1));
        
        // Print arrays
        System.out.println(Arrays.toString(friendsArray));
        System.out.println(friendsArrayList);
        
       
        
        
    }
}
    

