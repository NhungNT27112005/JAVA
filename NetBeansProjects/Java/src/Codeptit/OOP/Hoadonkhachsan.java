/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Hoadonkhachsan {
    static int cnt =1;
    public static class HD{
        private String ma;
        private String ten, sophong;
        Date start, end;
        private int dv, songay;

        public HD(String ten, String sophong, String start, String end, int dv) throws ParseException {
            this.ma = String.format("KH%02d", cnt++);
            this.ten = ten;
            this.sophong = sophong;
            this.dv = dv;
            SimpleDateFormat d = new SimpleDateFormat("dd/MM/yyyy");
            this.start = d.parse(start);
            this.end = d.parse(end);
            long diff = this.end.getTime() - this.start.getTime();
            this.songay = (int) (diff/(1000 * 60 *60 *24 ))+1;
        }
        public int getTiendv(){
           char tang = sophong.charAt(0);
           if(tang=='1') return 25;
           if(tang =='2') return 34;
           if(tang=='3') return 50;
           return 80;
        }
        public int getTong(){
            return songay * getTiendv() + dv;
        }
        public void in(){
            System.out.printf("%s %s %s %d %d", ma, ten,sophong, songay, getTong() );
        }
    }
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner (System.in);
        int n =sc.nextInt();
        ArrayList<HD> a = new ArrayList<>();
        for(int i=0;i<n;i++){
            sc.nextLine();
            HD s = new HD(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextInt());
            a.add(s);
        }
        a.sort(new Comparator<HD>() {
            @Override
            public int compare(HD o1, HD o2) {
                return o2.getTong() - o1.getTong();
            }
        });
        for(HD i: a){
            i.in();
            System.out.println("");
        }
    }
}



/*
3
Huynh Van Thanh   
103 
05/06/2010   
05/06/2010   
15
Le Duc Cong  
106 
08/03/2010   
01/05/2010   
220
Tran Thi Bich Tuyen   
207 
10/04/2010   
21/04/2010   
96
*/