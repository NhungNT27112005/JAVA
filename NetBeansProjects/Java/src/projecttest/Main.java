/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projecttest;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Main {
   public static void main(String[] args) {
        ArrayList<Account> accountList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CHUONG TRINH QUAN LY TAI KHOAN ---");
            System.out.println("1. Tao tai khoan moi");
            System.out.println("2. Xem thong tin tai khoan");
            System.out.println("3. Thoat");
            System.out.print("Vui long chon chuc nang (1-3): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    // 1. TẠO ACCOUNT
                    System.out.println("Tao tai khoan moi");
                    System.out.print("Nhap ten chu tai khoan: ");
                    String name = scanner.nextLine();
                    
           

                    System.out.print("Nhap so du ban dau: ");
                    int balance = scanner.nextInt();
                    scanner.nextLine(); 

                    System.out.print("Nhap so CCCD: ");
                    String cccd = scanner.nextLine();
                 
                    Account newAccount = new Account(name, balance, cccd);
                    accountList.add(newAccount);

                    System.out.println("TAO TAI KHOAN THANH CONG!");
                    System.out.println("So tai khoan cua ban la: " + newAccount.getAccountId());
                    break;

                case 2:
                    // 2. XEM THÔNG TIN NGƯỜI DÙNG
                    System.out.println("Xem thong tin tai khoan");
                    System.out.print("Nhap so tai khoan (ID) ban muon xem: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine(); 

                    Account foundAccount = null;
                    for (Account acc : accountList) {
                        
                            foundAccount = acc;
                            break; 
                    }

                    if (foundAccount != null) {
                        System.out.println(" Thong tin tai khoan tim thay");
                        foundAccount.display(); 
                    } else {
                        System.out.println(" KHONG TIM THAY tai khoan voi ID: " + searchId);
                    }
                    break;

                case 3:
                    // 3. THOÁT
                    System.out.println("Cam on ban da su dung dich vu. Tam biet!");
                    scanner.close(); 
                    System.exit(0); 
                    break;

                default:
                    System.out.println("=>LUA CHON KHONG HOP LE. Vui long chon lai tu 1 den 3.");
                    break;
            }
        }
    }
}
