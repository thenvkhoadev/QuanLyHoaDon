package ui;

import java.io.PrintWriter;

public class TongSoLuongHDOutputUi {
    private PrintWriter screenOut = null;

    public TongSoLuongHDOutputUi() {
        screenOut = new PrintWriter(System.out, true);
    }

    public void inSlTheoLoaiHD(int tongSoLuongPhongLoaiGio, int tongSoLuongPhongLoaiNgay) {

        screenOut.println("Tong so luong phong thue theo Gio la: " + tongSoLuongPhongLoaiGio);
        screenOut.println("Tong so luong phong thue theo Ngay la: " + tongSoLuongPhongLoaiNgay);
    }
}
