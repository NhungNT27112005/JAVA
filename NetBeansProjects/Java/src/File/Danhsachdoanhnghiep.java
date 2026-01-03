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
public class Danhsachdoanhnghiep {
    public static class DN{
        private String ma, ten;
        private int sosv;

        public DN(String ma, String ten, int sosv) {
            this.ma = ma;
            this.ten = ten;
            this.sosv = sosv;
        }
        public void in(){
            System.out.printf("%s %s %d", ma, ten, sosv);
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("D:\\Mycode\\NetBeansProjects\\Java\\DN.in.txt"));
        ArrayList<DN> a = new ArrayList<>();
        int t = sc.nextInt();
        while(t-->0){
            sc.nextLine();
            DN s = new DN(sc.nextLine(), sc.nextLine(), sc.nextInt());
            a.add(s);
        }
        a.sort(new Comparator<DN>() {
            @Override
            public int compare(DN o1, DN o2) {
                return o1.ma.compareTo(o2.ma);
            }
        });
        for(DN i:a){
            i.in();
            System.out.println("");
        }
    }
}
