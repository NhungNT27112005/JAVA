/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Sapxepdanhsachmathang {
    static int id =1;
    public static class MH{
        private String ma, ten, nhom;
        private double gmua, gban;

        public MH(String ten, String nhom, double gmua, double gban) {
            this.ma = String.format("%d", id++);
            this.ten = ten;
            this.nhom = nhom;
            this.gmua = gmua;
            this.gban = gban;
        }
        
        public double getLoinhuan(){
            double k = gban - gmua;
            return k;
        }

        public void output(){
            System.out.printf("%s %s %s %.2f", ma, ten, nhom, getLoinhuan());
        }
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<MH> a = new ArrayList<>();
        sc.nextLine();
        for(int i=0;i<n;i++){
            MH s = new MH(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble());
            sc.nextLine();
            a.add(s);
        }
        
        a.sort(new Comparator<MH>() {
            @Override
            public int compare(MH o1, MH o2) {
                return (int) ((double)o2.getLoinhuan() - (double)o1.getLoinhuan());
            }
        });
        
        for(MH i : a){
            i.output();
            System.out.println("");
        }
    }
}

/*
3
May tinh SONY VAIO
Dien tu
16400
17699
Tu lanh Side by Side
Dien lanh
18300
25999
Banh Chocopie
Tieu dung
27.5
37
*/