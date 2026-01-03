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
public class Demsolanxuathien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for(int t=1;t<=T;t++){
            System.out.printf("Test %d:\n", t);
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i=0;i<n;i++){
                a[i]= sc.nextInt();
                
            }
            int[] cnt = new int[1000001];
            for(int i=0;i<n;i++){
                cnt[a[i]]++;
            }
           for(int i=0;i<n;i++){
               if(cnt[a[i]]>0){
                   System.out.printf("%d xuat hien %d lan\n", a[i], cnt[a[i]]);
                   cnt[a[i]]=0;
               }
           }
        }
    }
}
