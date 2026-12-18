/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btt10t62;
/**
 *
 * @author DELL
 */
import java.util.ArrayList;

public class DSSach {
    private final ArrayList<Sach> ds = new ArrayList<>();

    public void themMoi(Sach s) {
        if (s == null) {
            return;
        }
        s.tinhThanhTien();
        ds.add(s);
    }

    public boolean xoaTheoMa(String maSach) {
        return ds.removeIf(s -> s.getMaSach().equalsIgnoreCase(maSach));
    }

    public boolean capNhatTheoMa(String maSach, double donGiaMoi, int soLuongMoi, String nxbMoi) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                s.capNhatThongTin(donGiaMoi, soLuongMoi, nxbMoi);
                return true;
            }
        }
        return false;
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

    public void thongKeTheoLoai() {
        int soSGK = 0, soSTK = 0;
        double tienSGK = 0, tienSTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                soSGK++;
                tienSGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                soSTK++;
                tienSTK += s.getThanhTien();
            }
        }

        System.out.printf("Sach giao khoa: %d cuon | Tong thanh tien: %.2f%n", soSGK, tienSGK);
        System.out.printf("Sach tham khao: %d cuon | Tong thanh tien: %.2f%n", soSTK, tienSTK);
    }
}