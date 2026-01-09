package hoaDonDatabase;

import entity.HoaDon;

public class TongDtHDDao {

    public HoaDon[] getAllHD(){
        return HoaDonDatabase.queryAllHD();
    }
}
