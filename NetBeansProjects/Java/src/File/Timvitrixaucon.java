/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Timvitrixaucon {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("D:\\Mycode\\NetBeansProjects\\Java\\STRING.in.txt"));
        int t = sc.nextInt();
        while(t-->0){
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            int n1 = s1.length();
            int n2 = s2.length();
            for(int i=0;i<=n1-n2;i++){
                int j=0;
                while(j<n2 && s1.charAt(i+j) == s2.charAt(j)) j++;
                if(j == n2) System.out.printf("%d \n", i+1);
            }
        }
        sc.close();
    }
}
