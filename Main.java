import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   static Scanner sc=new Scanner(System.in);
    public static void main(String[] args)
    {

        double balance=1000;
        boolean isRunning=true;
        int choice;
        while(isRunning)
        {


        System.out.println("======================================");
        System.out.println("WELCOME TO SBI BANK MANAGEMENT SYSTEM");
        System.out.println("======================================");

        System.out.println("\n 1.Show Balance \n 2.Deposit\n 3.Withdraw\n 4.Exit");
        System.out.println("======================================");

        System.out.print("Enter the option:");
        choice=sc.nextInt();

        switch (choice)
        {
            case 1:

                showBalance(balance);
                break;
            case 2:
                balance=balance+deposit();
                break;

            case 3:
                balance=balance-withdraw(balance);
                break;
            case 4:
                isRunning=false;
                System.out.println("EXIT");
                break;
//
            default:
                System.out.println("Invalid choice");
        }

        }
        sc.close();
        System.out.println("********************THANK YOU AND HAVE A NICE DAY********************");
    }
    static void showBalance(double balance)
    {
        System.out.println("");
        System.out.printf("%.2f\n",balance);
        System.out.println("********************");
    }

    static double deposit()
    {
        double amount;
        System.out.println("Enter the amount to deposit:");
        amount=sc.nextDouble();
        if(amount<0)
        {
            System.out.println("Invalid Amount");
            return 0;
        }
        else {
            return amount;
        }
    }


    static double withdraw(double balance)
    {
        double amount;
        System.out.println("Enter the amount to withdraw:");
        amount=sc.nextDouble();
        if(amount<0)
        {
            System.out.println("Invalid Amount");
            return 0;
        } else if (amount>balance) {
            System.out.println("INSUFFICIENT BALANCE");
            return 0;

        } else {
            return amount;
        }

    }

}