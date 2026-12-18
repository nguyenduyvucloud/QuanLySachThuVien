/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt11t62.newpackage;

/**
 *
 * @author DELL
 */
import java.util.ArrayList;

public class ThuVien {
    private final ArrayList<Sach> ds = new ArrayList<>();

    // 1. Them doi tuong Sach co san
    public void themSach(Sach sach) {
        if (sach != null) {
            ds.add(sach);
        }
    }

    // 2. Tao va them SachThamKhao tu thong tin co ban + thue
    public void themSach(String ma, String ngay, double donGia, int soLuong, String nxb, double thue) {
        ds.add(new SachThamKhao(ma, ngay, donGia, soLuong, nxb, thue));
    }

    // 3. Tao va them SachGiaoKhoa tu thong tin co ban + tinhTrangMoiCu
    public void themSach(String ma, String ngay, double donGia, int soLuong, String nxb, boolean tinhTrangMoiCu) {
        ds.add(new SachGiaoKhoa(ma, ngay, donGia, soLuong, nxb, tinhTrangMoiCu));
    }

    public void xuatDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    public double tongTienTatCa() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }
}