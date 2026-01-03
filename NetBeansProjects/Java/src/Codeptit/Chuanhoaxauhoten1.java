/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Chuanhoaxauhoten1 {
    /*
    public static String check(String s){
        String s1 = s.substring(0,1);
        String s2 = s.substring(1, s.length());
        s1 = s1.toUpperCase();
        s2 = s2.toLowerCase();
        return s1+s2;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s = sc.nextLine().trim();
            String[] a = s.split("\\s+");
            for(String x:a){
                System.out.print(check(x)+" ");
            }
            System.out.println("");
        }
    }
    */ 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String[] s = sc.nextLine().trim().toLowerCase().split("\\s+");
            StringBuilder sb =  new StringBuilder();
            
            for(String i : s){
                sb.append(Character.toUpperCase(i.charAt(0)));
                sb.append(i.substring(1));
                sb.append(" ");
            }
            System.out.println(sb.toString().trim());//để xóa dấu cách ở cuối
            
        }
    }
}
