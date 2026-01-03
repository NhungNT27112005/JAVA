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
public class Matrannhiphan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int dem=0;
        for(int i=0;i<n;i++){
            int cnt =0;
            int cnt0=0;
            int cnt1=0;
            for(int j=0;j<3;j++){
                int tmp = sc.nextInt();
                if(tmp==1) cnt1++;
                else cnt0++;
            }
            if(cnt1>cnt0) dem++;
        }
        System.out.print(dem);
    }
}
