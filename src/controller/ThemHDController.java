package controller;

import entity.HoaDon;
import entity.HoaDonGio;
import entity.HoaDonNgay;
import hoaDonDatabase.ThemHDData;
import ui.ThemHDOutputUi;

import java.time.LocalDate;

public class ThemHDController {
    private ThemHDOutputUi themHDOutputUi = null;
    private ThemHDData themHDData = null;

    public ThemHDController(){
        themHDOutputUi = new ThemHDOutputUi();
        themHDData = new ThemHDData();
    }

    public void themHD(String maHoaDon, LocalDate ngayHoaDon, String tenKhachHang, String maPhong, double donGia, double gioThue){
        //Khởi tạo biến hoaDonGio có kiểu HoaDonGio và sau đó khởi đối tượng HoaDonGio mới sau đó gán đối tượng cho hoaDonGio
        HoaDonGio hoaDonGio = new HoaDonGio(maHoaDon, ngayHoaDon, tenKhachHang, maPhong, donGia, gioThue);
        themHD(hoaDonGio);  // Thêm vào cơ sở dữ liệu
    }

    public void themHD(String maHoaDon, LocalDate ngayHoaDon, String tenKhachHang, String maPhong, double donGia, int ngayThue){
        //Khởi tạo biến hoaDonNgay có kiểu HoaDonNgay và sau đó khởi đối tượng HoaDonNgay mới sau đó gán đối tượng cho hoaDonNgay
        HoaDonNgay hoaDonNgay = new HoaDonNgay(maHoaDon, ngayHoaDon, tenKhachHang, maPhong, donGia, ngayThue);
        themHD(hoaDonNgay);  // Thêm vào cơ sở dữ liệu
    }

    private void themHD(HoaDon hd){
        themHDData.themHD(hd);
        themHDOutputUi.showKetQua();
    }
}
