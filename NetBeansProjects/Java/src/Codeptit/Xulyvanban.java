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
public class Xulyvanban {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String s= "";
        while(sc.hasNextLine()){
            s = sc.nextLine();
            String[] a = s.trim().toLowerCase().split("[.?!]");
            for(String i:a){
                i = i.trim();
                i = Character.toString(i.charAt(0)).toUpperCase() + i.substring(1);
                for(String j : i.split("\\s+")){
                    System.out.print(j+" ");
                    
                }
                System.out.println("");
            }
             System.out.println("");
        }
    }
}
