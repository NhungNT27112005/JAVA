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
public class Bosungdayso {
     public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int[] a = new int[n];
      int max_val =0;
      for(int i=0;i<n;i++){
          a[i] = sc.nextInt();
          if(a[i]>max_val) max_val=a[i];
      }
      int[] cnt = new int[max_val+1];
      for(int i=0;i<n;i++){
          cnt[a[i]]=1;
      }
      boolean check =true;
      for(int i=1;i<=max_val;i++){
          if(cnt[i]==0){
              System.out.println(i);
              check = false;
          }
      }
      if(check){
        System.out.print("Excellent!");
      }
  }
    
}
