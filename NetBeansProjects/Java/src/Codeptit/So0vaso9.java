/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class So0vaso9 {
    static ArrayList<Integer> a = new ArrayList<>();
    static void Try(int i, int n, String s){
        a.add(Integer.parseInt(s));
        if(i==n) return;
        Try(i+1, n, s+"0");
        Try(i+1, n, s+"9");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        Try(0,8,"9");
        Collections.sort(a);
        while(t-->0){
             int n = sc.nextInt();
             for(int i=0;i<a.size();i++){
                 if(a.get(i)%n==0){
                     System.out.println(a.get(i));
                     break;
                 }
             }
        }
    }
        
}
