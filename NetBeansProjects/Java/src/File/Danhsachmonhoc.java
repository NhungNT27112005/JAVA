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
public class Danhsachmonhoc {
    public static class MH{
        private String ma, ten;
        private int sotin;

        public MH(String ma, String ten, int sotin) {
            this.ma = ma;
            this.ten = ten;
            this.sotin = sotin;
        }
        
        public void in(){
            System.out.printf("%s %s %d\n", ma, ten, sotin);
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        ArrayList<MH> a = new ArrayList<>();    
        int t = sc.nextInt();
        while(t-->0){
            sc.nextLine();
            MH s = new MH(sc.nextLine(), sc.nextLine(), sc.nextInt());
            a.add(s);
        }
        a.sort(new Comparator<MH>() {
            @Override
            public int compare(MH o1, MH o2) {
                return o1.ten.compareTo(o2.ten);
            }
        });
        for(MH i : a){
            i.in();
        }
    }
}
