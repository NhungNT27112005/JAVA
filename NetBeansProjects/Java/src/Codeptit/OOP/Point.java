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


public class Point{
    /*
    static class point{
        double x, y;
         public void get(Scanner sc){
             x = sc.nextDouble();
             y = sc.nextDouble();
         }
         
        
    }
    
    static double distance(point a, point b){
        return Math.sqrt(Math.pow((a.x - b.x),2) + Math.pow(a.y -b.y, 2));
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            point a = new point();
            point b = new point();
            a.get(sc);
            b.get(sc);
            System.out.printf("%.4f\n", distance(a,b));
        }
    }
*/
    
    private double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    
    public double distance(Point b){
        return Math.sqrt(Math.pow(this.x - b.x, 2)+ Math.pow(this.y -b.y, 2));
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            Point a = new Point(sc.nextDouble(), sc.nextDouble());
            Point b = new Point(sc.nextDouble(), sc.nextDouble());
            double k = a.distance(b);
            System.out.printf("%.4f", k);
            System.out.println("");
         
        }
    }
}
