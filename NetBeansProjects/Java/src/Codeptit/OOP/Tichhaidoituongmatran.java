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
public class Tichhaidoituongmatran {
    public static class Matrix{
        private int n, m;
        private int[][] a;

        public Matrix(int n, int m) {
            this.n = n;
            this.m = m;
            this.a = new int[n][m];
        }
        public void nextMatrix(Scanner sc ){
            for(int i=0;i<n;i++){
                for(int j =0;j<m;j++){
                    a[i][j] = sc.nextInt();
                }
            }
        }
        public Matrix mul(Matrix b){
            Matrix c = new Matrix(this.n, b.m);
            for(int i=0;i<this.n;i++){
                for(int j =0;j<b.m;j++){
                    int sum =0;
                    for(int k = 0;k<this.m;k++){
                        sum += this.a[i][k] * b.a[k][j];
                    }
                    c.a[i][j] = sum;
                }
                
            }
            return c;
        }
        
        public String toString(){
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    sb.append(a[i][j]).append(" ");
                    
                }
                sb.append("\n");
            }
            return sb.toString();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), p = sc.nextInt();
        Matrix a = new Matrix(n,m);
        a.nextMatrix(sc);
        Matrix b = new Matrix(m,p);
        b.nextMatrix(sc);
        System.out.println(a.mul(b));
    }
}

/*
3 4 3
1 2 3 4
4 2 3 1
2 4 1 3
1 1 1
2 2 2
3 3 3
4 4 4
*/