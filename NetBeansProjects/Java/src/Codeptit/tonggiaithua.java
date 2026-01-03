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
public class tonggiaithua {
    
    public static long giaithua(int n) {
        long tmp=1;
        for (int i=1;i<=n;i++){
            tmp *=i;
        }
         return tmp;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long tonggt=0;
        for (int i=1;i<=n;i++){
            tonggt += giaithua(i);
        }
        System.out.print(tonggt);
    }
   
}

