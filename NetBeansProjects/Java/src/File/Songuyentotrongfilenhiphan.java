/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.TreeMap;

/**
 *
 * @author Admin
 */
public class Songuyentotrongfilenhiphan {
    static boolean check(int n){
        if(n<2) return false;
        for(int i=2;i<= Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream (new FileInputStream("SONGUYEN.in")));
        TreeMap<Integer, Integer> a = new TreeMap<>();
        ArrayList<Integer> list = (ArrayList<Integer>) ois.readObject();
        for(Integer num : list ){
            if(check(num)){
                if(a.get(num)==null) a.put(num, 1);
                else a.put(num, a.get(num) +1);
            }
        }
        a.forEach((k,v)->{
            System.out.printf("%d %d\n", k, v);
        });
    }
}
