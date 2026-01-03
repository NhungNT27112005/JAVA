/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileNotFoundException;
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
public class Danhsachluutru {
    static int cnt =1;
    public static class KH{
        private String ma, name, maphong, start, end;

        public KH(String name, String maphong, String start, String end) {
            this.ma = String.format("KH%02d", cnt++);
            this.name = name;
            this.maphong = maphong;
            this.start = start;
            this.end = end;
        }
        public int songay() throws ParseException{
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date d1 = sdf.parse(start);
            Date d2 = sdf.parse(end);
            long diff = d2.getTime()- d1.getTime();
            return (int) (diff/(1000 * 60 * 60  * 24));
        }
        public void in() throws ParseException{
            System.out.printf("%s %s %s %d", ma, name, maphong, songay());
        }
    }
    public static void main(String[] args) throws FileNotFoundException, ParseException {
        Scanner sc = new Scanner(new File("KHACH.in.txt"));
        ArrayList<KH> a = new ArrayList<>();
        
        int t = sc.nextInt();
        sc.nextLine();
        
        while(t--> 0){
            String ten = sc.nextLine();
            String maphong = sc.nextLine();
            String start = sc.nextLine();
            String end = sc.nextLine();
            KH s = new KH(ten, maphong, start, end);
            a.add(s);
        }
        a.sort(new Comparator<KH>() {
            @Override
            public int compare(KH o1, KH o2) {
                try {
                    return o2.songay() - o1.songay();
                } catch (ParseException ex) {
                    return 0;
                }
            }
        });
        for(KH i : a){
            i.in();
            System.out.println("");
        }
    
    }
}
