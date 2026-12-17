package dethi;

public class kiemtranamnhuan {
    public boolean tinhnamnhuan(int nam){
        if(nam<1|| nam>9999){
            throw new IllegalArgumentException("nam phai >1 va <9999");
        }
        if(nam%4 ==0 && nam %100 != 0 ){
            return true;
        }
        return false;
    }
}
