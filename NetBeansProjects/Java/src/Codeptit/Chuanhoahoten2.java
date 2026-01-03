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
public class Chuanhoahoten2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String[] s = sc.nextLine().trim().toLowerCase().split("\\s+");
            StringBuilder sb = new StringBuilder();
            for(int i=1;i<s.length -1 ;i++){
               sb.append(Character.toUpperCase(s[i].charAt(0)));
               sb.append(s[i].substring(1));
               sb.append(" ");
            } 
            
            sb.append(Character.toUpperCase(s[s.length-1].charAt(0)));
            sb.append(s[s.length-1].substring(1));
            
            sb.append(", ");
            sb.append(s[0].toUpperCase());
            
            System.out.println(sb.toString());
            
        }
    }
}
