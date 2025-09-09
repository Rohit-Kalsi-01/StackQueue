package opps;

class Vehicalss{
    void name(){
        System.out.println("Name of the vehical");
    }
}

class carss extends Vehicalss{
    void carr(){
        System.out.println("Its ia supraaa");
    }
}
class motars extends Vehicalss{
    void bike(){
        System.out.println("its a yamahahah");
    }
}

public class hierarchicalinheritance {
    public static void main(String[] args) {
        motars m=new motars();
        carss c=new carss();

        c.name();
        m.name();
    }
}
