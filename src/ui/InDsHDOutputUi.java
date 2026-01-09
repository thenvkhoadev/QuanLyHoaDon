package ui;

import entity.HoaDon;
import entity.HoaDonGio;
import entity.HoaDonNgay;

import java.io.PrintWriter;

public class InDsHDOutputUi {
    private PrintWriter screenOut = null;

    public InDsHDOutputUi() {
        screenOut = new PrintWriter(System.out, true);
    }

    public void inDSHD(HoaDon[] dshd) {
        if (dshd == null){
            return;
        }

        for (HoaDon hd : dshd) {
            if (hd == null) {
                continue;
            }
            screenOut.println("Ma Hoa Don: " + hd.getMaHoaDon());
            screenOut.println("Ngay Tao Hoa Don: " + hd.getNgayHoaDon());
            screenOut.println("Ten Khach Hang: " + hd.getTenKhachHang());
            screenOut.println("Ma Phong: " + hd.getMaPhong());
            screenOut.println("Don Gia: " + hd.getDonGia());
            if(hd instanceof HoaDonGio) {
                screenOut.println("Gio Thue: " + ((HoaDonGio) hd).getGioThue());
            } else if (hd instanceof HoaDonNgay) {
                screenOut.println("Ngay Thue: " + ((HoaDonNgay) hd).getNgayThue());
            }
            screenOut.println("Thanh Tien: " + hd.tongTien());
            screenOut.println("------------------------------------");
        }

    }

    public void inDSHD(HoaDon[] listHd, int size) {

        for(int i = 0; i < size; i ++ ) {
            HoaDon hd = listHd[i];
            screenOut.println("Ma Hoa Don: " + hd.getMaHoaDon());
            screenOut.println("Ngay Tao Hoa Don: " + hd.getNgayHoaDon());
            screenOut.println("Ten Khach Hang: " + hd.getTenKhachHang());
            screenOut.println("Ma Phong: " + hd.getMaPhong());
            screenOut.println("Don Gia: " + hd.getDonGia());
            if(hd instanceof HoaDonGio) {
                screenOut.println("Gio Thue: " + ((HoaDonGio) hd).getGioThue());
            } else if (hd instanceof HoaDonNgay) {
                screenOut.println("Ngay Thue: " + ((HoaDonNgay) hd).getNgayThue());
            }
            screenOut.println("Thanh Tien: " + hd.tongTien());
            screenOut.println("------------------------------------");
        }

    }
}
