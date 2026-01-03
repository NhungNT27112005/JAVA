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
public class chiatamgiac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            double n = sc.nextDouble();
            double h = sc.nextDouble();
            for(double i = 1; i < n; i++){
                double p = i/n;
                double curh = h*(Math.sqrt(p));
                System.out.printf("%.6f ",curh);
}
       System.out.println("");
     
        }
    }
}
