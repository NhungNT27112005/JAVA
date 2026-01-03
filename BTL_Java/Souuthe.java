import java.util.Scanner;
public class Souuthe {
    static boolean check1(char x){
        if(x >= '0' && x<='9') return true;
        return false;
    } 
    static String check2(String s){
        if(s.charAt(0)=='0') return "INVALID";
        int n =s.length();
        int c =0;
        
        for(int i=0;i<n;i++){
            if(!check1(s.charAt(i))){
                return "INVALID";
            }
            if((s.charAt(i)-'0') %2==0) c++; 
        }
        if (n%2==0 && c>n-c) return "YES";
        if(n%2 !=0 && c<n-c) return "YES";
        return "NO";
           
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t =sc.nextInt();
        while(t-->0){
            String s = sc.next();
            System.out.println(check2(s));
        }
    }
    
}
