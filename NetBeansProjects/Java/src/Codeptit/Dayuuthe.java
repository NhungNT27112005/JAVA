/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Dayuuthe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String[] s = sc.nextLine().split(" ");
            int c = 0;
            int l =0;
            for(String x: s){
                int k  = Integer.parseInt(x);
                if(k%2==0){
                    c++;
                }
                else l++;
            }
            if(s.length%2==0 && c>l) System.out.println("YES");
            else if(s.length%2!=0 && c<l) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}

/*
2
11 22 33 44 55 66 77
23 34 45 56 67 78 89 90 121 131 141 151 161 171
*/