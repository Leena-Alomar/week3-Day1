import java.util.Scanner;
public class Main{
public static void main(String[] args) {

    Account account1 = new Account("111234","Leena",4000);
    Account sara = new Account("566888","Sara",6000);
    Account maha = new Account("992974","Maha",12000);
    Account noura = new Account("298732","Noura",2000);
    Scanner input=new Scanner(System.in);
    System.out.println("Welcome To ATM ! \nWould You Like To 1.Debit 2.Credit 3.Transfer Money 4.Check Balance 5.Exit");
    int choice=input.nextInt();

    if(choice==1){
        System.out.println("Please Entre Amount of Money You Want To Debit : ");
        int amount= input.nextInt();
        account1.debit(amount);
    }
    else if(choice==2){
        System.out.println("Please Entre Amount of Money You Want To Credit : ");
        int amount= input.nextInt();
        account1.credit(amount);
    }
    else if(choice==3){
        System.out.println("Please Entre Amount of Money You Want To Transfer : ");
        int amount= input.nextInt();
        System.out.println("Please Entre Amount of Account You Want To Transfer To 1-Sara 2-Maha 3-Noura) : ");
        int acc1= input.nextInt();
        Account acc =null;
        if(acc1==1){
            acc=sara;
            account1.tanrsferTo(amount, acc);
        }
        else if(acc1==2){
            acc=maha;
            account1.tanrsferTo(amount, acc);
        }
        else if(acc1==3){
            acc=noura;
            account1.tanrsferTo(amount, acc);
        }
        else {
            System.out.println("Please Entre a Valid Option! ");
        }
    }
    else if(choice==4){
        account1.getBalance();
    }
    else if(choice==5){
        System.out.println("Exit ");
    }
    else{
        System.out.println("Please Entre a Valid Option! ");
    }

    Employee e1 =new Employee("112234","Leena",14000);
    System.out.println(e1.toString());
    System.out.println("The Employee:"+e1.getName()+" gets Annual Salary of: "+e1.getAnnualSalary());
    System.out.println("The Employee: "+e1.getName()+" Raised Salary is: "+e1.raisedSalary(10));

  }
}
