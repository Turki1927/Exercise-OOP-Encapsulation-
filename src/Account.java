

public class Account {
    private String id;
    private String name;
    private int balance ;


//    public Account() {
//
//
//    }

    public Account(String id, String name) {
        this.id = id;
        this.name = name;

    }

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {

return name;
    }


    public  int getBalance(){
        return balance;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public  int credit(int amount){
        if (amount>0) {
            balance += amount;
        }else {
            System.out.println("Deposit must be greater than 0");
        }

        return balance;
    }

    public  int debit (int amount){
        if(amount>0) {
            if (balance>=amount) {
                balance -= amount;
            }else {
                System.out.println("Insufficient account balance");
            }
        }else{
            System.out.println("withdrewed must be greater than 0");
        }


        return balance;
    }

//    public  int  tranferTo (Account account1,Account account2 , int amount){
//     int accDip= account1.getBalance()-amount;
//     account1.debit(accDip);
//        account2.credit(amount);
//return accDip;
//    }


    public  int transfeTo (Account another , int amount){
        if (amount>0){
            if (balance>=amount){
                this.debit(amount);
                another.credit(amount);
            }else   {
                System.out.println("Insufficient account balance");
            }
        }else{
            System.out.println("Transfer amount must be greater than 0");
        }
        return this.balance;
    }

public String toString(){

        return "Account id=" + id + ", name=" + name + ", balance=" + balance;
}





}