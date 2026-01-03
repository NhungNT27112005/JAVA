/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package File;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.TreeMap;

/**
 *
 * @author Admin
 */
/*
public class Thu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            String s = sc.next();
            ArrayList<Character> a = new ArrayList<>();
            int sum =0;
            for(int i =0;i<s.length();i++){
                if(Character.isDigit(s.charAt(i))){
                    sum += s.charAt(i)-'0';
                }
                else a.add(s.charAt(i));
            }
            Collections.sort(a);
            StringBuilder res = new StringBuilder();
            for(Character i : a){
                res.append(i);
            }
            res.append(sum);
            System.out.println(res.toString());
        }
    }
}
*/
public class Thu{
    static boolean check(int n){
        if(n<2) return false;
        for(int i=2;i<= Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("SONGUYEN.in")));
        TreeMap<Integer, Integer> map = new TreeMap<>();
        ArrayList<Integer> list = (ArrayList<Integer>) ois.readObject();
        for(Integer num : list){
            if(check(num)){
                if(map.get(num)==null) map.put(num, 1);
                else map.put(num, map.get(num)+1);
            }
        }
        map.forEach((k, v)->{
            System.out.printf("%d %d\n", k, v);
        });
    }
}
