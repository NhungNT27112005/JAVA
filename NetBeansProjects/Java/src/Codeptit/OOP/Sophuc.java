/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Codeptit.OOP;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Sophuc {
    public static class SP{
        int thuc, ao;

        public SP(int thuc, int ao) {
            this.thuc = thuc;
            this.ao = ao;
        }
        public SP add(SP b){
            return new SP(this.thuc+b.thuc, this.ao + b.ao);
        }
        public SP mul(SP b){
            int r = this.thuc*b.thuc - this.ao * b.ao;
            int i = this.thuc*b.ao + this.ao *b.thuc;
            return new SP(r,i);
        }
        public String toString(){
            return thuc + " "+ "+"+" "+ao+"i";
        }
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            SP a = new SP(sc.nextInt(), sc.nextInt());
            SP b = new SP(sc.nextInt(), sc.nextInt());
            SP c = a.add(b).mul(a);
            SP d =  a.add(b).mul(a.add(b));
            System.out.printf("%s, %s\n", c, d);
        }
        
    }
}
