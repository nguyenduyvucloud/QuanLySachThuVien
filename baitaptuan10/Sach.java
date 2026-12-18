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

public abstract class Sach implements IThanhTien {
    protected String Masach;
    protected String Ngaynhap;
    protected double Dongia;
    protected int Soluong;
    protected String Nhaxuatban;
    protected double thanhTien;

    public Sach() {
    }

    public Sach(String Masach, String Ngaynhap, double Dongia, int Soluong, String Nhaxuatban) {
        this.Masach = Masach;
        this.Ngaynhap = Ngaynhap;
        this.Dongia = Dongia;
        this.Soluong = Soluong;
        this.Nhaxuatban = Nhaxuatban;
    }

    public void nhap(Scanner sc) {
        System.out.print("Ma sach: ");
        Masach = sc.nextLine().trim();
        System.out.print("Ngay nhap: ");
        Ngaynhap = sc.nextLine().trim();
        System.out.print("Don gia: ");
        Dongia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("So luong: ");
        Soluong = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nha xuat ban: ");
        Nhaxuatban = sc.nextLine().trim();
    }

    public String getMaSach() {
        return Masach;
    }

    public double getDonGia() {
        return Dongia;
    }

    public String getNhaXuatBan() {
        return Nhaxuatban;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void capNhatThongTin(double donGiaMoi, int soLuongMoi, String nxbMoi) {
        this.Dongia = donGiaMoi;
        this.Soluong = soLuongMoi;
        this.Nhaxuatban = nxbMoi;
        tinhThanhTien();
    }

    @Override
    public String toString() {
        return "ma " + Masach + " | ngaynhap " + Ngaynhap
                + " | dongia " + Dongia + " | soluong " + Soluong + " | NXB " + Nhaxuatban;
    }
}