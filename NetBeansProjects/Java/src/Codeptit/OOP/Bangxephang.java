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
public class Bangxephang {
    public static class SV{
        private String ten;
        private int sobai, submit;

        public SV(String ten, int sobai, int submit) {
            this.ten = ten;
            this.sobai = sobai;
            this.submit = submit;
        }

        @Override
        public String toString() {
            return ten +" "+ sobai +" "+ submit;
        }
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        ArrayList<SV> a = new ArrayList<>();
        //sc.nextLine();
        for(int i=0;i<n;i++){
           sc.nextLine();
           a.add(new SV(sc.nextLine(), sc.nextInt(), sc.nextInt()));
        }
        a.sort(new Comparator<SV>() {
            @Override
            public int compare(SV o1, SV o2) {
                if(o1.sobai==o2.sobai && o1.submit == o2.submit){
                    return o1.ten.compareTo(o2.ten);
                }
                else{
                    if(o1.sobai == o2.sobai){
                        return o1.submit - o2.submit;
                    }
                    else return o2.sobai - o1.sobai;
                }
            }
        });
        for(SV i: a){
            System.out.println(i);
        }
    }
}

/*
2
Nguyen Van Nam
168 600
Tran Thi Ngoc
168  600
*/