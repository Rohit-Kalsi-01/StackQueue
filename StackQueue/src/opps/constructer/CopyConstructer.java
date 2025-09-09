package opps.constructer;

class copy{

    String s;
    int n;

    copy(String s,int n){
        this.s=s;
        this.n=n;
    }
    // copy contructer
    copy(copy obj){
        this.s=obj.s;
        this.n=obj.n;
    }
}


public class CopyConstructer {
    public static void main(String[] args) {
        System.out.println("Simple construter");
        copy o=new copy("Rohit ",2);
        System.out.println(o.s+o.n);

        System.out.println("copy construter");
        copy o2=new copy(o);
        System.out.println(o.s+o.n);
    }
}
