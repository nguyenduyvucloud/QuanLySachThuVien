/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt11t62.newpackage;

/**
 *
 * @author DELL
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ThuVien tv = new ThuVien();

        // 1. Them doi tuong Sach da tao san
        Sach sCoSan = new SachGiaoKhoa("SGK00", "18/12/2026", 10000, 2, "GD", true);
        tv.themSach(sCoSan);

        int chon;
        do {
            System.out.println("\n=== TUAN 11 - THU VIEN ===");
            System.out.println("1. Them Sach tham khao (overload double)");
            System.out.println("2. Them Sach giao khoa (overload boolean)");
            System.out.println("3. Xuat danh sach");
            System.out.println("4. Tong tien tat ca sach");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine().trim());

            switch (chon) {
                case 1 -> {
                    System.out.print("Ma: "); String ma = sc.nextLine().trim();
                    System.out.print("Ngay: "); String ngay = sc.nextLine().trim();
                    System.out.print("Don gia: "); double dg = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("So luong: "); int sl = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("NXB: "); String nxb = sc.nextLine().trim();
                    System.out.print("Thue: "); double thue = Double.parseDouble(sc.nextLine().trim());
                    tv.themSach(ma, ngay, dg, sl, nxb, thue);
                }
                case 2 -> {
                    System.out.print("Ma: "); String ma = sc.nextLine().trim();
                    System.out.print("Ngay: "); String ngay = sc.nextLine().trim();
                    System.out.print("Don gia: "); double dg = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("So luong: "); int sl = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("NXB: "); String nxb = sc.nextLine().trim();
                    System.out.print("Tinh trang (moi/cu): ");
                    String tt = sc.nextLine().trim().toLowerCase();
                    boolean moi = tt.equals("moi") || tt.equals("m") || tt.equals("true");
                    tv.themSach(ma, ngay, dg, sl, nxb, moi);
                }
                case 3 -> tv.xuatDanhSach();
                case 4 -> System.out.printf("Tong tien tat ca sach: %.2f%n", tv.tongTienTatCa());
            }
        } while (chon != 0);
    }
}