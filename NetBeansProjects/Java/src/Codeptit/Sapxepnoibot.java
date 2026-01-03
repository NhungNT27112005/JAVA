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
public class Sapxepnoibot {
    static void in(int[] a, int n, int step){
        System.out.printf("Buoc %d: ", step);
        for(int i=0;i<n;i++){
            System.out.printf("%d ", a[i]);
        }
        System.out.println("");
    }
    public static boolean check(int[] a, int n){
        for(int i=0;i<n-1;i++){
            if(a[i]> a[i+1]){
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a= new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1;j++){
                if(a[j]>a[j+1]){
                    int tmp= a[j];
                    a[j] = a[j+1];
                    a[j+1] = tmp;
                }
            }
            in(a,n,i+1);
            if(check(a,n)) break;// nếu mà sắp xếp đúng rồi thì dừng k nổi bọt nữa
            
        }
    }
}
