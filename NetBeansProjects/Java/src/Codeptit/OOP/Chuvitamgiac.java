/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Chuvitamgiac {
    public static class Point{
        double x,y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
        
    }
    public static double distance(Point a , Point b){
        return Math.sqrt((Math.pow(a.x-b.x,2)) + (Math.pow(a.y - b.y, 2)));
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            double x1 = sc.nextDouble(); double y1 = sc.nextDouble(); 
            double x2 = sc.nextDouble(); double y2 = sc.nextDouble(); 
            double x3 = sc.nextDouble(); double y3 = sc.nextDouble(); 
            
            Point p1 = new Point(x1, y1);
            Point p2 = new Point(x2, y2);
            Point p3 = new Point(x3, y3);
            
            double a = distance(p1, p2);
            double b = distance(p2, p3);
            double c = distance(p1, p3);
            
            if(a+b<=c || a+c<=b || b+c<=a){
                System.out.println("INVALID");
            }
            else{
                System.out.printf("%.3f", a+b+c);
                System.out.println("");
            }
        }
                
    }
}
