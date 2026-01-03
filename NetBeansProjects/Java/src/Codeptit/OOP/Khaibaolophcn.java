/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

//import static Codeptit.OOP.Khaibaolophcn.chuvi;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Khaibaolophcn {
    /*
    public static class Rectange{
        int w, h;
        String c;
        public void get(Scanner sc){
            w = (int) sc.nextDouble();
            h = (int) sc.nextDouble();
            c = sc.next();
        }
    }
    
    static int dientich(Rectange x){
        return x.w * x.h;
    }
    static int chuvi(Rectange x){
        return (x.w + x.h)*2;
    }
    
    static String mausac(Rectange x){
        String ans ="";
        ans += x.c.substring(0,1).toUpperCase();
        ans += x.c.substring(1).toLowerCase();
        return ans;
    } 
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectange x = new Rectange();
        x.get(sc);
        if(x.w <=0 || x.h <=0 ){
            System.out.println("INVALID");
        } 
        else{
            System.out.println(chuvi(x) +" "+ dientich(x) +" "+mausac(x));
        }
    }
*/
    //c2 
    static String doi(String c){
        String ans ="";
        ans += Character.toUpperCase(c.charAt(0));
        ans += c.substring(1).toLowerCase();
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt(), h = sc.nextInt();
        String c = sc.next();
        if(w<=0 || h<=0){
            System.out.println("INVALID");
        }
        else{
            System.out.printf("%d %d %s", (w+h)*2, w*h, doi(c));
        }
        
    }
}


