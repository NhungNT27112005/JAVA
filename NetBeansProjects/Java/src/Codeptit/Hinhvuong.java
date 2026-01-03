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
public class Hinhvuong {
    static int minhcn(int a , int b, int c, int d){
        return Math.min(Math.min(Math.min(a, b), c), d);
    }
    static int maxhcn(int a , int b, int c, int d){
        return Math.max(Math.max(Math.max(a, b), c), d);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a1x = sc.nextInt(); 
        int a1y = sc.nextInt();
        int a2x = sc.nextInt(); 
        int a2y = sc.nextInt(); 
        
        int b1x = sc.nextInt();
        int b1y = sc.nextInt();
        int b2x = sc.nextInt();
        int b2y = sc.nextInt();
        
        int minx = minhcn(a1x,a2x,b1x,b2x);
        int maxx = maxhcn(a1x,a2x,b1x,b2x);
        
        int miny = minhcn(a1y,a2y,b1y,b2y);
        int maxy = maxhcn(a1y,a2y,b1y,b2y);
        
        int c = Math.max(maxx- minx, maxy-miny);
        System.out.print(c*c);
        
          
    }
}
