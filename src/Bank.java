import java.util.Scanner;
public class Bank {
    String acno;
    String achn;
    int bal;
    int deposit(int a)
    {
         bal = bal + a;
        return bal;
    }
    int withdrawl(int a){
        bal = bal - a;
        return bal;
    }
    public static void main(String[] args) {
    Bank kriti = new Bank();
        System.out.println("Enter A/c holder name");
    Scanner scan = new Scanner(System.in);
      kriti.achn = scan.nextLine();
        System.out.println("Enter your A/c numbber");
        kriti.acno = scan.nextLine();
        System.out.println("Enter your Balance");
        kriti.bal = scan.nextInt();
        System.out.println(kriti.achn);
        System.out.println(kriti.acno);
        System.out.println("your avaiable balance is "+kriti.bal);
        System.out.println("would you like withdrawl or deposit\n 1 for deposit \n 2 for withdrawl");
     int opt = scan.nextInt();
     switch (opt)
     {
         case 1:
             System.out.println("how much money want to deposit");
             int depo = scan.nextInt();
             int d = kriti.deposit(depo);
             System.out.println("you have deposit "+depo+" available balance "+d);
             break;
         case 2:
             System.out.println("how much money want to withdrwal");
             int with = scan.nextInt();
             int w = kriti.withdrawl(with);
             System.out.println("you have deposit "+with+" available balance "+w);
             break;
         default:
             System.out.println("Please enter valid input");
             break;

     }

    }
}
