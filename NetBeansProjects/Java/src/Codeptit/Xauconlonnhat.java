/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Xauconlonnhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        StringBuilder res = new StringBuilder();
        char maxChar = 0;
        for(int i= s.length()-1;i>=0;i--){
            char c = s.charAt(i);
            if(c >= maxChar){
                res.append(c);
                maxChar = c;
            }
        }
        System.out.println(res.reverse().toString());
    }
}
