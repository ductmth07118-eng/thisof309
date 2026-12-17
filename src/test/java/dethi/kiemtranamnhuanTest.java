package dethi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class kiemtranamnhuanTest {
kiemtranamnhuan ktrnamnhuan;
@BeforeEach
    public void setup(){
    ktrnamnhuan = new kiemtranamnhuan();
}
@Test
    public void kiemtranamnhuankhonghople10000(){
    assertThrows(IllegalArgumentException.class,()->ktrnamnhuan.tinhnamnhuan(10000));
}
    @Test
    public void kiemtranamnhuankhonghople0(){
        assertThrows(IllegalArgumentException.class,()->ktrnamnhuan.tinhnamnhuan(0));
    }
    @Test
    public void kiemtranamnhuanfalse401(){
  assertEquals(false,ktrnamnhuan.tinhnamnhuan(401));
    }
    @Test
    public void kiemtranamnhuanfalse9998(){
     assertEquals(false,ktrnamnhuan.tinhnamnhuan(9998));
    }
    @Test
    public void kiemtranamnhuanfalse9999(){
        assertEquals(false,ktrnamnhuan.tinhnamnhuan(9999));
    }
    @Test
    public void kiemtranamnhuan4(){
    assertEquals(true,ktrnamnhuan.tinhnamnhuan(4));
    }
}