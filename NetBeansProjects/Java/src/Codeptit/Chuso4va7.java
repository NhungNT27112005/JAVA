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
public class Chuso4va7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int cnt1=0;
        int cnt2=0;
        for (int i=0;i<s.length();i++){
            if(s.charAt(i) == '4'){
                cnt1++;
            }
            else if(s.charAt(i) =='7')
            {
                cnt2++;
            }
            
        }
        int tong =cnt1+cnt2;
        if(tong ==4 || tong ==7){
            System.out.println("YES");
        }
        else  System.out.println("NO");
        
    }
}
