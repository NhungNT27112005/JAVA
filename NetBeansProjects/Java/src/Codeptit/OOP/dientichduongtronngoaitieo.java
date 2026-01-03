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
public class dientichduongtronngoaitieo {
     public static class TG{
        private double x,y;

        public TG(double x, double y) {
            this.x = x;
            this.y = y;
        }
        public double distance(TG b){
            return Math.sqrt(Math.pow(this.x-b.x,2)+ Math.pow(this.y- b.y,2));
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        while(n-->0){
        double x1 = sc.nextDouble(); double y1 = sc.nextDouble();
        double x2 = sc.nextDouble(); double y2 = sc.nextDouble();
        double x3 = sc.nextDouble(); double y3 = sc.nextDouble();
        
        TG a = new TG(x1, y1);
        TG b = new TG(x2, y2);
        TG c = new TG(x3, y3);
        
        double A, B, C;
        A = a.distance(b);
        B = b.distance(c);
        C = a.distance(c);
        

        
        if(A+B<=C || A+C<=B || B+C<=A){
            System.out.println("INVALID");
        }
        else{
            double p = (A+B+C)/2.0;
            double s = Math.sqrt(p *(p-A) * (p-B) * (p-C));
            double r = A*B*C/(4*s);
            double dtnt = Math.PI* Math.pow(r, 2);
            System.out.printf("%.3f\n", dtnt);
        }
        }
    }
}
