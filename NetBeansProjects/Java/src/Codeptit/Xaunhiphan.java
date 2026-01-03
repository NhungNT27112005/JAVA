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
public class Xaunhiphan {
    static long[] f = new long[94];// lưu xâu 
    static int Try(int n, long k){
        if(n==1) return 0;
        if(n==2) return 1;
        if(k<=f[n-2]) return Try(n-2, k);// nếu k< độ dài xâu f[n-2] nên vt k nằm trong đó
        else return Try(n-1, k-f[n-2]);// còn lại k sẽ nằm ở xâu f[n-1]
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        f[0] = 0;
        f[1] = 1;
        for(int i=2;i<=93;i++){
            f[i] = f[i-2] + f[i-1];
        }
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            long k = sc.nextLong();
            System.out.println(Try(n,k));
        }
    }
}
