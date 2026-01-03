/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Timtuthuannghichdainhat {
    static boolean check(String s){
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) != s.charAt(s.length()-i-1)) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map = new LinkedHashMap<>();
        int maxlen =0;
       while(sc.hasNext()){
           String x = sc.next();
           if(check(x)){
               map.put(x, map.getOrDefault(x, 0)+1);
               maxlen = Math.max(maxlen, x.length());
           }
       }
       for(String w : map.keySet()){
           if(w.length() == maxlen){
               System.out.println(w+" "+ map.get(w));
           }
       }
    }
}
