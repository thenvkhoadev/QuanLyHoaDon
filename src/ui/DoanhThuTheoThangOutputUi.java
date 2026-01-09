package ui;

import java.io.PrintWriter;

public class DoanhThuTheoThangOutputUi {
    private PrintWriter screenOut = null;

    public DoanhThuTheoThangOutputUi() {
        screenOut = new PrintWriter(System.out, true);
    }

    public void inDTTheoThang(int date, double tongDoanhThu ) {
        screenOut.println("Tong doanh thu trong thang " + date + " la: " + tongDoanhThu);
    }
}
