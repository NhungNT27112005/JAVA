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
public class Sochinhphuong {
    public static boolean check(int n) {
        int x = (int)Math.sqrt(n);
        if(x*x==n){
            return true;
        }
        else return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            if(check(n)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
 
}
