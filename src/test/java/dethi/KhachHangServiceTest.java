package dethi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KhachHangServiceTest {
KhachHangService khachHangService;
        @BeforeEach
    public void setup(){
    khachHangService = new KhachHangService();
        }
        @Test
     public void testkhachhangdiemamkhonghopleam1(){
                    assertThrows(IllegalArgumentException.class,()->khachHangService.themkhachhang(new KhachHang("kh01","duc",17,-1,"kim cuong")));
        }
    public void testkhachhangdiemamkhonghopleamlonhon10000(){
        assertThrows(IllegalArgumentException.class,()->khachHangService.themkhachhang(new KhachHang("kh01","duc",17,11000,"kim cuong")));
    }
    @Test
    public void themkhachhanghople0(){
            assertEquals(true,khachHangService.themkhachhang(new KhachHang("kh01","duc",17,0,"kim cuong")));
    }
    @Test
    public void themkhachhanghopl1(){
        assertEquals(true,khachHangService.themkhachhang(new KhachHang("kh01","duc",17,1,"kim cuong")));
    }
    @Test
    public void themkhachhanghople999(){
        assertEquals(true,khachHangService.themkhachhang(new KhachHang("kh01","duc",17,999,"kim cuong")));
    }
    @Test
    public void themkhachhanghople1000(){
        assertEquals(true,khachHangService.themkhachhang(new KhachHang("kh01","duc",17,1000,"kim cuong")));
    }
    @Test
    public void themkhachhangkhonghoplemanull(){
            assertThrows(IllegalArgumentException.class,()->khachHangService.themkhachhang(new KhachHang("","duc",17,1000,"kim cuong")));
    }
    @Test
    public void themkhachhangkhonghopletennull(){
        assertThrows(IllegalArgumentException.class,()->khachHangService.themkhachhang(new KhachHang("kh01","",17,1000,"kim cuong")));
    }
    @Test
    public void themkhachhangkhonghoplehangkhachhangnull(){
        assertThrows(IllegalArgumentException.class,()->khachHangService.themkhachhang(new KhachHang("kh01","duc",17,1000,"")));
    }
}