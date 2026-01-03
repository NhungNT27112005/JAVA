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
public class Khaibaolopthisinh {

    public static class ts{
        String ten, ns;
        double d1,d2,d3,tong;
        public void nhap(Scanner sc){
            ten = sc.nextLine();
            ns = sc.nextLine();
            d1 = sc.nextDouble();
            d2 = sc.nextDouble();
            d3 = sc.nextDouble();
            
        }
      public double tongdiem(ts a){
           tong = a.d1 + a.d2+ a.d3;
          return  tong;      
      }
       
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ts a = new ts();
        a.nhap(sc);
        
        System.out.print(a.ten+" "+ a.ns+" ");
        System.out.printf("%.1f",a.tongdiem(a));
    }
}
