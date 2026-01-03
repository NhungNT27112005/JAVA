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

// tim vtri nho nhat roi dua ve tung vtri 0,1,..
public class Sapxepchon {
     static void in(int[] a, int n, int step){
        System.out.printf("Buoc %d: ", step);
        for(int i=0;i<n;i++){
            System.out.printf("%d ", a[i]);
        }
        System.out.println("");
    }
     
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
           
        }
        for(int i=0;i<n-1;i++){
            int min_index= i;
            for(int j=i+1;j<n;j++){
                if(a[j]< a[min_index]){
                    min_index=j;
                }
            }
            int tmp=a[i];
            a[i]= a[min_index];
            a[min_index]=tmp;
            in(a,n,i+1);
        }
        
    }
}
