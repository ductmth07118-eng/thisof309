package dethi;

import java.util.ArrayList;
import java.util.List;

public class KhachHangService {
    List<KhachHang> khachHangList = new ArrayList<>();
    KhachHang k = new KhachHang();
    public boolean themkhachhang(KhachHang khachHang){
        if(khachHang == null){
            throw new IllegalArgumentException("doi tuong khach hang k dc null");
        }
        if (khachHang.getMakh() == null || khachHang.getMakh().trim().isEmpty() || khachHang.getHoten() == null ||
                khachHang.getHoten().trim().isEmpty() || khachHang.getTuoi() < 0 || khachHang.getHangthanhvien() == null
                || khachHang.getHangthanhvien().trim().isEmpty())
         {
            throw new IllegalArgumentException("cac truong k dc null, tuoi phai >0");
        }
        if(khachHang.getDiemtichluy()<0|| khachHang.getDiemtichluy()>10000){
            throw new IllegalArgumentException("diem tich luy cua khach hang phai >0 va <10000");
        }
        khachHangList.add(khachHang);
        return true;
    }
}
