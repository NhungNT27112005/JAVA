/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

/**
 *
 * @author Admin
 */
public class Thisinh {
    public static String chuanhoa(String s){
        s = s.toLowerCase().trim();
            StringBuilder sb = new StringBuilder();
            String[] p = s.split("\\s+");
            for(String i: p){
               sb.append(Character.toUpperCase(i.charAt(0)));
               sb.append(i.substring(1));
               sb.append(" ");
            }
            return sb.toString().trim();
    }
    
    static int cnt =1;
    public static class TS{
        private String ma, ten;
        private double diem;
        private String dtoc;
        private int kv;
       
        public TS(String ma, String ten, double diem, String dtoc, int kv) {
            this.ma = String.format("TS%02d", cnt++);
            this.ten = chuanhoa(ten);
            this.diem = diem;
            this.dtoc = dtoc;
            this.kv = kv;
        }
        public double getDiemuutien(){
            if(kv == 1) return 1.5;
            if(kv == 2) return 1;
            if(kv == 3) return 0;
            if(dtoc.equals("Kinh")) return 0;
            return 1.5;
        }
        public double getTong(){
            return diem + getDiemuutien();
        }
        public String getTt(){
            if(getTong() >= 20.5) return "Do";
            return "Truot";
        }
       
        
        
    }
    public static void main(String[] args) {
        
    }
}
