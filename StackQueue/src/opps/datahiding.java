package opps;

class  bank{

    // Private data (data hiding)
    private long curbalance=0;

    // Bank_id is checked for authentication
    long bank_id;
    String name;


    // Getter function to modify private data
    public long get_balance(long id){
        // Checking whether the user is
        // authorised or unauthorised

        // Comparing bank_id of user and the given Id
        // then only it will get access
        if(this.bank_id==id){
            // Return current balance
            return  curbalance;
        }
        // Unauthorised user
        return -1;
    }

    // Setter function
    public void set_balance(long balance,long id){
        // Comparing bank_id of user and the given Id
        // then only it will get access
        if(this.bank_id==id) {
            // Update balance in current ID
            curbalance = curbalance + balance;
        }
    }

}


public class datahiding {
    public static void main(String[] args) {
        // Creating employee object of bank type
        bank emp=new bank();
// Assigning employee object values
        emp.bank_id=12345;
        emp.name="Rohit";
        // _emp.get_balance(123456)
        emp.set_balance(10000,12345);

        // This will no get access as bank_id is given wrong
        // so
        // unauthorised user is not getting access that is
        // data hiding
        long emp_balance= emp.get_balance(12345);
        // As this time it is valid user it will get access

        // Display commands
        System.out.println("User name"+" "+emp.name);

        System.out.println("Bank_ID"+" "+emp.bank_id);

        System.out.println("Current Balance"+" "+emp_balance);

    }
}
