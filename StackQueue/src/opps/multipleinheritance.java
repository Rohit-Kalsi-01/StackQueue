package opps;

interface Landvehicle{
    default  void a(){
        System.out.println("yup");
    }
}
interface Watervehicle{
    default  void s(){
        System.out.println("yupppp");
    }
}
class forboth implements Landvehicle,Watervehicle{
    void e(){
        System.out.println("e");
    }
}

public class multipleinheritance {
    public static void main(String[] args) {
        forboth f=new forboth();
        f.e();
        f.s();
        f.a();
    }
}
