package opps;
class Vehicals{
    void name(){
        System.out.println("Name of the vehical");
    }
}

class cars extends Vehical{
    void carr(){
        System.out.println("Its ia supraaa");
    }
}
class motar extends cars{
    void bike(){
        System.out.println("its a yamahahah");
    }
}

public class multilevelinheritance {
    public static void main(String[] args){
        motar m=new motar();
        m.bike();
        m.carr();
        m.name();
    }
}
