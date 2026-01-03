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
public class Phantichthuasonguyento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=1;i<=t;i++){
            System.out.printf("Test %d: ",i);
            int n = sc.nextInt();
            int x= (int)Math.sqrt(n);
            for(int j=2;j<=x;j++){
                int cnt=0;
                while(n%j==0){
                    n/=j;
                    cnt++;
                }
                if(cnt>0){
                System.out.printf("%d(%d) ", j,cnt);
            }
                
            } 
            if(n>1){
                System.out.printf("%d(1)", n);
            }
            System.out.println("");
        }
    }
}
