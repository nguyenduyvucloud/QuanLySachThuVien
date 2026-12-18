/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt10t62;

/**
 *
 * @author DELL
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        int chon;
        do {
            System.out.println("\n=== BAI 10 - QUAN LY SACH ===");
            System.out.println("1. Them Sach giao khoa");
            System.out.println("2. Them Sach tham khao");
            System.out.println("3. Xoa sach theo ma");
            System.out.println("4. Cap nhat sach theo ma");
            System.out.println("5. Thong ke theo loai");
            System.out.println("6. Xuat danh sach");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine().trim());

            switch (chon) {
                case 1 -> {
                    SachGiaoKhoa sgk = new SachGiaoKhoa();
                    sgk.nhap(sc);
                    ds.themMoi(sgk);
                }
                case 2 -> {
                    SachThamKhao stk = new SachThamKhao();
                    stk.nhap(sc);
                    ds.themMoi(stk);
                }
                case 3 -> {
                    System.out.print("Nhap ma can xoa: ");
                    String ma = sc.nextLine().trim();
                    System.out.println(ds.xoaTheoMa(ma) ? "Da xoa." : "Khong tim thay.");
                }
                case 4 -> {
                    System.out.print("Nhap ma can cap nhat: ");
                    String ma = sc.nextLine().trim();
                    System.out.print("Don gia moi: ");
                    double dg = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("So luong moi: ");
                    int sl = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("NXB moi: ");
                    String nxb = sc.nextLine().trim();
                    System.out.println(ds.capNhatTheoMa(ma, dg, sl, nxb) ? "Da cap nhat." : "Khong tim thay.");
                }
                case 5 -> ds.thongKeTheoLoai();
                case 6 -> ds.xuatDanhSach();
            }
        } while (chon != 0);
    }
}