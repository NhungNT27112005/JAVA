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
public class Uocsonguyenlonnhat {
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- >0){
            long ans=1;
            long n = sc.nextLong();
            long x = (long)Math.sqrt(n);
            for(int i=2;i<=x;i++){
                while(n%i==0){
                    n/=i;
                    ans=i;
                }
            }
            if(n>1){
                ans=n;
                
            }
            System.out.println(ans);
        }
    }
}

