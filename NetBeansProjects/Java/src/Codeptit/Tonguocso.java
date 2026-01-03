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
public class Tonguocso {
    static int MAX = 2000000;
    static int[] spf= new int[MAX+1];
    //xử lý sàng
    static void sang(){
        for(int i=2;i<=MAX;i++){
            spf[i] = i;
        }
        for(int i=2;i*i<=MAX;i++){
            if(spf[i]==i){
                for(int j=i*i;j<=MAX;j+=i){
                    if(spf[j]==j){
                        spf[j] = i;
                    }
                }
            }
        }
    }
    
    static long factorSum(int x){
        long sum =0;
        while(x>1){
            sum += spf[x];
            x/= spf[x];
        }
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sang();
        long ans =0;
        for(int i=0;i<n;i++){
            int x = sc.nextInt();
            ans += factorSum(x);
            
        }
        System.out.println(ans);
    }
}

