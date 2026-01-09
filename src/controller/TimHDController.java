package controller;

import entity.HoaDon;
import hoaDonDatabase.TimHDData;
import ui.InDsHDOutputUi;
import ui.TimHDOutputUi;

public class TimHDController {
    private TimHDData timHDData = null;
    private InDsHDOutputUi inDsHDOutputUi = null;
    private TimHDOutputUi timHDOutputUi = null;

    public TimHDController() {
        timHDData = new TimHDData();
        timHDOutputUi = new TimHDOutputUi();
        inDsHDOutputUi = new InDsHDOutputUi();
    }

    public void timHD(String hoaDonID) {
        //Gửi thông điêp đến timHDData truy cập timHD và lưu vào biến hoaDon có kiểu HoaDon
        HoaDon hoaDon = timHDData.timHD(hoaDonID);
        //Nếu hoaDon đó không null
        if (hoaDon != null) {
            //Gửi thông điệp đến timHDOutputUi để hiển thị kết quả
            timHDOutputUi.showKetQua();
            //tạo 1 mảng chỉ hoaDon lưu vào biến hoaDonArray
            HoaDon[] hoaDonArray = { hoaDon };
            inDsHDOutputUi.inDSHD(hoaDonArray, 1);
        } else {
            System.out.println("Hoa Don khong duoc tim thay cho ID: " + hoaDonID);
        }
    }

}
