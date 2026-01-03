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
public class Sapxepchen {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.printf("Buoc %d: ", i);
           int tmp= a[i];
           int j=i-1;
           while(j>=0 && a[j] > tmp){
               a[j+1] = a[j];
               j--;
           }
           a[j+1] = tmp;
           for(int k=0;k<=i;k++ ){
               System.out.printf("%d ", a[k]);
           }
           System.out.println("");
        }  
    }
}
