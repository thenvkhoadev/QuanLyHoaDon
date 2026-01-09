package hoaDonDatabase;

import entity.HoaDon;

public class TongSoLuongHDDao {

    public HoaDon[] getAllHD(){
        return HoaDonDatabase.queryAllHD();
    }
}
