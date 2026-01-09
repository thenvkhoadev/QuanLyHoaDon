package controller;

import entity.HoaDon;
import entity.HoaDonGio;
import entity.HoaDonNgay;
import hoaDonDatabase.TongSoLuongHDDao;
import ui.TongSoLuongHDOutputUi;

public class TongSoLuongHDController {
    private TongSoLuongHDOutputUi tongSoLuongHDOutputUi = null;
    private TongSoLuongHDDao tongSoLuongHDDao = null;

    public TongSoLuongHDController(TongSoLuongHDOutputUi tongSoLuongHDOutputUi, TongSoLuongHDDao tongSoLuongHDDao){
        this.tongSoLuongHDOutputUi = tongSoLuongHDOutputUi;
        this.tongSoLuongHDDao = tongSoLuongHDDao;
    }

    public TongSoLuongHDController() {
        tongSoLuongHDOutputUi = new TongSoLuongHDOutputUi();
        tongSoLuongHDDao = new TongSoLuongHDDao();
    }

    public void tinhTongSoLuongTheoLoai() {
        int tongPhongTheoGio = 0, tongPhongTheoNgay = 0;
        HoaDon[] dsHD = tongSoLuongHDDao.getAllHD();

        for (HoaDon hoaDon : dsHD) {
            if(hoaDon instanceof HoaDonGio){
                tongPhongTheoGio++;
            } else if(hoaDon instanceof HoaDonNgay){
                tongPhongTheoNgay++;
            }
        }
        tongSoLuongHDOutputUi.inSlTheoLoaiHD(tongPhongTheoGio, tongPhongTheoNgay);
    }
}
