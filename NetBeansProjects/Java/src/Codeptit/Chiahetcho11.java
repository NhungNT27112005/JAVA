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
public class Chiahetcho11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
             BigInteger a = sc.nextBigInteger();
             if(a.mod(new BigInteger("11")).equals(BigInteger.ZERO)){
                 System.out.println("1");
             }
             else{
                 System.out.println("0");
             }
        }
    }
}
