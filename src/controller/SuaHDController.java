package controller;

import hoaDonDatabase.SuaHDData;
import ui.SuaHDOutputUi;

import java.time.LocalDate;

public class SuaHDController {
    private SuaHDOutputUi suaHDOutputUi = null;
    private SuaHDData suaHDData = null;

    public SuaHDController() {
        suaHDOutputUi = new SuaHDOutputUi();
        suaHDData = new SuaHDData();
    }

    public void suaHD(String hoaDonID, LocalDate ngayHoaDon, String tenKhachHang, String maPhong, double donGia, double gioThue){
        // Gửi thông điệp đến suaHDData truy cập suaHD với các thông số trên
        suaHDData.suaHD(hoaDonID, ngayHoaDon, tenKhachHang, maPhong, donGia, gioThue);
        //Xong sẽ gửi thông điệp tới suaHDOutputUi để in ra thông báo
        suaHDOutputUi.showKetQua();
    }

    public void suaHD(String hoaDonID, LocalDate ngayHoaDon, String tenKhachHang, String maPhong, double donGia, int ngayThue){
        // Gửi thông điệp đến suaHDData truy cập suaHD với các thông số trên
        suaHDData.suaHD(hoaDonID, ngayHoaDon, tenKhachHang, maPhong, donGia, ngayThue);
        //Xong sẽ gửi thông điệp tới suaHDOutputUi để in ra thông báo
        suaHDOutputUi.showKetQua();
    }
}
