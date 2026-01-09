package hoaDonDatabase;

import entity.HoaDon;

public class InHDData {

    public InHDData() {
        HoaDonDatabase.initDatabase();
    }

    public HoaDon[] getAllHD() {
        return HoaDonDatabase.queryAllHD();
    }

    public int getCountHD() {
        return HoaDonDatabase.getCountHD();
    }
}
