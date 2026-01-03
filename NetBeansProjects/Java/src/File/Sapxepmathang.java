/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Sapxepmathang {
    static int cnt =1;
    public static class MH{
        private String ma, ten, nhom;
        private double gmua, gban;

        public MH(String ten, String nhom, double gmua, double gban) {
            this.ma = String.format("MH%02d", cnt++);
            this.ten = ten;
            this.nhom = nhom;
            this.gmua = gmua;
            this.gban = gban;
        }
        
        public double loinhuan(){
            return gban - gmua;
        }
        
        public void in(){
            System.out.printf("%s %s %s %.2f\n", ma, ten, nhom, loinhuan());
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATHANG.in"));
        ArrayList<MH> a = new ArrayList<>();
        int t = sc.nextInt();
        while(t-->0){
            sc.nextLine();
            MH s = new MH(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble());
            a.add(s);
        }
        a.sort(new Comparator<MH>() {
            @Override
            public int compare(MH o1, MH o2) {
                return Double.compare(o2.loinhuan(), o1.loinhuan());
            }
        });
        for(MH i : a){
            i.in();
        }
    }
}
