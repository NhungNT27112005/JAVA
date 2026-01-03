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
public class HCN {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dai = sc.nextInt();
        int rong = sc.nextInt();
        
        if (dai <= 0 || rong <= 0) {
            System.out.println(0);
        } else {
            int cv = (dai + rong) * 2;
            int dt = dai * rong;
            System.out.println(cv + " " + dt);
        }
    }
}
