public class Account {


    private String id;
    private String name;
    private int balance;

    public Account(){

    }
    public Account(String id,String name,int balance){
        this.id=id;
        this.name=name;
        this.balance=balance;
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getBalance(){
        System.out.println("Your Current Balance is: "+balance);
        return balance;
    }
    public int credit(int amount){
        if(balance>0){
            balance=amount+balance;
            System.out.println("Your Current Balance is: "+balance);
        }

        return balance;
    }
    public int debit(int amount){
        if(balance>0){
            balance=balance-amount;
            System.out.println("Your Current Balance is: "+balance);
        }else{
            System.out.println("Your Current Balance is less than wanted debit! "+balance);
        }

        return balance;
    }
    public int tanrsferTo(int amount, Account acc){
        if(balance>0) {
            balance = balance - amount;
            acc.credit(amount);
            System.out.println("Transferd Amount " + amount+" To "+acc.getName());
            System.out.println("Your Current Balance is: "+balance);

        }else{
            System.out.println("Your Current Balance is less than wanted debit! "+balance);
        }
        return balance;
    }
}
