/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.HashSet;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Tapturiengcuahaixau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            HashSet<String> st = new HashSet<>();
            String s1[] = sc.nextLine().split("\\s");
            String s2= sc.nextLine();
            for(String x:s1){
                if(!s2.contains(x)){
                    st.add(x);
                }
            
            }
            for(String i : st){
                System.out.print(i+" ");
            }
            System.out.println("");
        }
    }
}
