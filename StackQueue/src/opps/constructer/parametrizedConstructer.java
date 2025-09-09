package opps.constructer;

class obj3{
    String s;
    int n;

    obj3(String s,int n){
        this.s=s;
        this.n=n;
    }
}


public class parametrizedConstructer {
    public static void main(String[] args) {
        obj3 o=new obj3("Rohit Kalsi",2);

        System.out.println(o.n+o.s);
    }
}
