/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt09t62;

import java.util.Scanner;

/**
 *
 * @author DELL
 */
import java.util.Scanner;

public class Sach {
    protected String maSach, ngayNhap, nxb;
    protected double donGia;
    protected int soLuong;

    public void nhap(Scanner sc) {
        System.out.print("Ma: "); maSach = sc.nextLine().trim();
        System.out.print("Ngay nhap: "); ngayNhap = sc.nextLine().trim();
        System.out.print("Don gia: "); donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("So luong: "); soLuong = Integer.parseInt(sc.nextLine().trim());
        System.out.print("NXB: "); nxb = sc.nextLine().trim();
    }

    public double thanhTien() { return soLuong * donGia; }

    public void xuat() {
        System.out.println(maSach + " | " + ngayNhap + " | " + donGia + " | " + soLuong + " | " + nxb + " | TT: " + thanhTien());
    }
}