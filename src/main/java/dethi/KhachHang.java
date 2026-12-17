package dethi;

public class KhachHang {
private String makh;
private String hoten;
private int tuoi;
private int diemtichluy;
private String hangthanhvien;

    public KhachHang() {
    }

    public KhachHang(String makh, String hoten, int tuoi, int diemtichluy, String hangthanhvien) {
        this.makh = makh;
        this.hoten = hoten;
        this.tuoi = tuoi;
        this.diemtichluy = diemtichluy;
        this.hangthanhvien = hangthanhvien;
    }

    public String getMakh() {
        return makh;
    }

    public void setMakh(String makh) {
        this.makh = makh;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public int getDiemtichluy() {
        return diemtichluy;
    }

    public void setDiemtichluy(int diemtichluy) {
        this.diemtichluy = diemtichluy;
    }

    public String getHangthanhvien() {
        return hangthanhvien;
    }

    public void setHangthanhvien(String hangthanhvien) {
        this.hangthanhvien = hangthanhvien;
    }
}
