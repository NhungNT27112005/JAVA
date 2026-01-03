/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 *
 * @author Admin
 */
public class Sothuannghichtrongfile {
    static boolean check(int n){
        String s = Integer.toString(n);
        if(s.length() %2 ==0 || s.length() <= 1) return false;
        for(int i=0;i<s.length()/2;i++){
            if(s.charAt(i) != s.charAt(s.length()-i-1)) return false;
        }
        for(int i=0;i<s.length();i++){
            int x = s.charAt(i) - '0';
            if(x %2 == 0) return false; 
        }
        return true;
    }
    
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream is1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream is2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        
        ArrayList<Integer> a = (ArrayList<Integer>) is1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>) is2.readObject();
        
       TreeMap<Integer, Integer> mp1 = new TreeMap<>();
       HashMap<Integer, Integer> mp2 = new HashMap<>();
       
       for(Integer n : a){
           if(check(n)){
               if(mp1.get(n)==null) mp1.put(n, 1);
               else mp1.put(n, mp1.get(n) + 1);
           }
       }
       for(Integer m : b){
           if(check(m)){
               if(mp2.get(m)==null) mp2.put(m, 1);
               else mp2.put(m, mp2.get(m) + 1);
           }
       }
       int cnt =0;
       int dem =0;
       for(Integer i : mp1.keySet()){
           if(mp2.containsKey(i)){
               cnt = mp1.get(i) + mp2.get(i);
               System.out.println(i + " " + cnt );
               dem ++;
               if(dem ==10) break;
           }
       }
    }
}
