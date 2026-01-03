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
public class Diemcanbang {
    static int tong(int[] a, int n, int x, int y){
        int sum =0;
        for(int i=x;i<=y;i++){
            sum += a[i]; 
        }
        return sum;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int t = sc.nextInt();
       while(t-->0){
           int n = sc.nextInt();
           int[] a = new int[n+1];
           for(int i=1;i<= n;i++){
               a[i] = sc.nextInt();
               a[i] += a[i-1];
           }
           boolean ok=true;
           for(int i=2;i<n;i++){
               if(a[i-1]== a[n] - a[i]){
                   System.out.println(i);
                   ok=false;
                   break;
               }
           }
           if(ok) System.out.println(-1);
       }
    }
}
