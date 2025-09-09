package opps.constructer;

class over{

    String s;
    int n;
    char c;


    over(String s){
        this.s=s;
    }

    over(String s,int n){
        this.s=s;
        this.n=n;
    }
    over(String s,int n,char c){
        this.s=s;
        this.n=n;
        this.c=c;
    }
}


public class ContructerOverloading {
    public static void main(String[] args) {
        //First obj
        over o1=new over("Rohit");
        System.out.println(o1.s);

        //second obj
        over o2=new over("Rohit",4);
        System.out.println(o2.s+o2.n);

        //First obj
        over o3=new over("Rohit",4,'c');
        System.out.println(o3.s+o3.n+o3.c);

    }
}
