/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Hieusonguyenlonnhat1 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
           BigInteger a = new BigInteger(sc.next());
           BigInteger b = new BigInteger(sc.next());
           int max = Math.max(a.toString().length(), b.toString().length());
            BigInteger ans = a.subtract(b).abs();
            String res = ans.toString();
            while(res.length() < max){
                res = '0'+res;
            }
            System.out.println(res);
            
        }
            
    }
}
