/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.Scanner;
import java.util.TreeSet;

/**
 *
 * @author Admin
 */
public class Giaocuahaidayso {
    static boolean check(int[] a, int n, int x){
        for(int i=0;i<n;i++){
            if(a[i]==x) return true;
        }
        return false;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> set = new TreeSet<>();
        
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a= new int[n];
        int[] b = new int[m];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
            
        }
        for(int i=0;i<m;i++){
            b[i]= sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(check(b,m,a[i])){
                set.add(a[i]);
            }
        }
        for(int x: set){
            System.out.print(x+" ");
        }
        
    }
    
}
