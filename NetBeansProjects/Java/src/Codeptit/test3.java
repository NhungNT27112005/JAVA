/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class test3 {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
    int n =sc.nextInt();
    ArrayList arr = new ArrayList<>();
    for(int i=0;i<n;i++){
        int tmp=sc.nextInt();
        arr.add(tmp);
    }
    Collections.sort(arr, new Comparator<Integer>(){
        @Override
        public int compare(Integer o1, Integer o2) {
            return o1-o2;
        }
    });
       for(Object x : arr){
           System.out.println(x);
       }  
       
    }
}
