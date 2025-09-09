package opps;

class Vehical{
    void name(){
        System.out.println("Name of the vehical");
    }
}

class car extends Vehical{
    void carr(){
        System.out.println("Its ia supraaa");
    }
}


public class singleinheritance {
    public static void main(String[] args) {
        car s=new car();
        s.name();
        s.carr();
    }
}
