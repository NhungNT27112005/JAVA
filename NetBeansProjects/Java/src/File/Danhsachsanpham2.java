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
public class Danhsachsanpham2 {
    public static class SP{
        private String ma, ten;
        private int gia, tg;

        public SP(String ma, String ten, int gia, int tg) {
            this.ma = ma;
            this.ten = ten;
            this.gia = gia;
            this.tg = tg;
        }
        public void in(){
            System.out.printf("%s %s %d %d\n", ma, ten, gia, tg);
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        ArrayList<SP> a = new ArrayList<>();
        
        int t = sc.nextInt();
        while(t-->0){
            sc.nextLine();
            SP s = new SP(sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt());
            a.add(s);
        }
        a.sort(new Comparator<SP>() {
            @Override
            public int compare(SP o1, SP o2) {
                if(o1.gia == o2.gia){
                    return o1.ma.compareTo(o2.ma);
                }
                else return o2.gia - o1.gia;
            }
        });
        for(SP i: a){
            i.in();
        }
    }
}
