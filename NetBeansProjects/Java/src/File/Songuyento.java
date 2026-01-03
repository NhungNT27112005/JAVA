/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Admin
 */

/*
cho 1 file text có tên "28tech_number.txt" chứa không quá 100000 số nguyên, nhiệm vụ của bạn là lọc ra các số nguyên tố trong file này và lưu lại trong file "28tech_prime.txt" theo thứ tự tăng dần
input: 28 14 3 7 20 19 5 7
out: 3 5 7 7 19
*/
public class Songuyento {
    static boolean nt(int n){
        if(n<2) return false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        try{
            FileWriter w = new FileWriter("28tech_prime.txt", true);
            File file = new File("28tech_number.txt");
            Scanner sc = new Scanner(file);
            while(sc.hasNextInt()){
                int x = sc.nextInt();
                if(nt(x)){
                    w.write(x + " ");
                }
            }
            w.close();
            //sc.close();
        } catch(IOException ex){
            System.out.println(ex);
        }
    }
}
