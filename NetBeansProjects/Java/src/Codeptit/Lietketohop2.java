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
public class Lietketohop2 {
    static int n, k, cnt =0;
    static int[] x = new int[100];
    
    static void inkq(){
        for(int i=1;i<=k;i++){
            System.out.printf("%d", x[i]);
        }
        System.out.print(" ");
    }
    
    static void Try(int i){
        for(int j = x[i-1]+1;j<=n-k+i;j++){
            x[i]= j;
            if(i==k){
                inkq();
                cnt++;
            }
            else Try(i+1);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n= sc.nextInt();
        k = sc.nextInt();
        Try(1);
        System.out.println("");
        System.out.printf("Tong cong co %d to hop", cnt);
    }
        
}
