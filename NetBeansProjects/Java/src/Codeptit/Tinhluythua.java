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
public class Tinhluythua {
    static long mod = 1000000007;
    static long binpow(long a, long b){
        if(b==0) return 1;
        if(b%2==1) return binpow(a,b-1)*a%mod;
        long x = binpow(a,b/2);
        return x*x%mod;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            long a = sc.nextLong();
            long b = sc.nextLong();
            if(a==0 && b==0) break;
            System.out.println(binpow(a,b));
        }
        
    }  
}

