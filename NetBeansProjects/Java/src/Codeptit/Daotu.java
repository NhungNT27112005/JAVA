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
public class Daotu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String[] s = sc.nextLine().trim().split("\\s+");
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<s.length;i++){
                StringBuilder w = new StringBuilder(s[i]);
                sb.append(w.reverse());
                sb.append(" ");
            }
            System.out.println(sb.toString().trim());
        }
    }
}
