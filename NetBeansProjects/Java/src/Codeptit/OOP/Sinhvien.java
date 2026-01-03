/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Sinhvien { 
    private static int id =1;
    private String maSV, ten, lop, day;
    private double gpa;

    public Sinhvien() {
        this.maSV = "B20DCCN" + String.format("%03d" , id++);
        this.ten = "" ;
        this.lop = "" ;
        this.day = "" ;
        this.gpa = 0 ;
    }
    public void Input(Scanner sc){
        ten = sc.nextLine();
        lop = sc.nextLine();
        day = sc.nextLine();
        gpa = sc.nextDouble();
        
        String[] ns = day.split("/");
        if(ns[0].length() == 1) ns[0] = "0"+ns[0];
        if(ns[2].length() ==1 ) ns[1] = "0" + ns[1];
        day = ns[0] + "/"+ns[1] +"/"+ns[2];
        
    }
    public void Output(){
        System.out.printf("%s %s %s %s %.2f\n", maSV, ten, lop, day, gpa);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Sinhvien[] sv = new Sinhvien[n];
        sc.nextLine();
        for(int i=0;i<n;i++){
            sv[i] = new Sinhvien();
            sv[i].Input(sc);
            sv[i].Output();
        }
        
        
    }
    
}
/*
1
Nguyen Van An
D20CQCN01-B
2/12/2002
3.19
*/