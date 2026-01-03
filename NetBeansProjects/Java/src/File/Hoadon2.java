/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Hoadon2 {
    static int cntkh =1;
    static int cntmh =1;
    static int cnthd =1;
    public static class KH{
        private String makh, tenkh, gt, ns, dc;

        public KH( String tenkh, String gt, String ns, String dc) {
            this.makh = String.format("KH%03d", cntkh++);
            this.tenkh = tenkh;
            this.gt = gt;
            this.ns = ns;
            this.dc = dc;
        }
        
    }
    
    public static class MH{
        String mamh, tenmh, dv;
        long gmua, gban;

        public MH(String tenmh, String dv, long gmua, long gban) {
            this.mamh = String.format("MH%03d", cntmh++);
            this.tenmh = tenmh;
            this.dv = dv;
            this.gmua = gmua;
            this.gban = gban;
        }
        
    }
    
    public static class HD{
        String mahd;
        KH kh;
        MH mh;
        int sl;

        public HD(KH kh, MH mh, int sl) {
            this.mahd = String.format("HD%03d", cnthd++);
            this.kh = kh;
            this.mh = mh;
            this.sl = sl;
        }
        public long thanhtien(){
            return mh.gban * sl;
        }
        public void in(){
            System.out.printf("%s %s %s %s %s %d %d %d %d\n", mahd, kh.tenkh, kh.dc, mh.tenmh, mh.dv, mh.gmua, mh.gban, sl, thanhtien());
        }
    }
    
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc1 = new Scanner(new File("KH.in"));
        int t = Integer.parseInt(sc1.nextLine());
        Map<String, KH> mpkh = new HashMap<>();
        
        for(int i=0;i<t;i++){
          KH kh =  new KH(sc1.nextLine(), sc1.nextLine(), sc1.nextLine(), sc1.nextLine());
          mpkh.put(kh.makh, kh);
        }
        
        
        Scanner sc2 = new Scanner(new File("MH.in"));
        int m = Integer.parseInt(sc2.nextLine());
        Map<String, MH> mpmh = new HashMap<>();
        
        for(int i=0;i<m;i++){
           
           String ten = sc2.nextLine();
            String dv  = sc2.nextLine();
            long gmua  = Long.parseLong(sc2.nextLine());
            long gban  = Long.parseLong(sc2.nextLine());

            MH mh = new MH(ten, dv, gmua, gban);
            mpmh.put(mh.mamh, mh);
        }
        
        Scanner sc3 = new Scanner(new File("HD.in"));
        int k = Integer.parseInt(sc3.nextLine());
        
        for(int i=0;i<k;i++){
           String[] p = sc3.nextLine().trim().split("\\s+");
           KH kh = mpkh.get(p[0]);
           MH mh = mpmh.get(p[1]);
           int sl = Integer.parseInt(p[2]);
           HD hd = new HD(kh, mh, sl);
           hd.in();
        }
               
    }   
}
