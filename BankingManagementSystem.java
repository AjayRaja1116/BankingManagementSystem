import java.util.*;
class BankAccount
{
    public int  number;
    private String name;
    private double balance;
    private ArrayList<String> transactions=new ArrayList<>();
    BankAccount(int number,String name,double balance)
    {
        this.number=number;
        this.name=name;
        this.balance=balance;
    }
    public void depositmoney(double deposit)
    {
        if(deposit<=0)
        {
            System.out.println("Invalid input");
        }
        else
        {
            balance+=deposit;
            transactions.add("Deposit: "+deposit);
        }
    }
    public void withdrawmoney(double money)
    {
        if(money<=balance)
        {
            balance-=money;
            transactions.add("Withdraw: "+money);
        }
        else
        {
            System.out.println("Insufficient balance");
        }
    }
    public void balancemoney()
    {
        System.out.println("Balance: "+balance);
    }
    public void transactionmoney()
    {
        for(String trans:transactions)
        {
            System.out.println(trans);
        }
    }
    public void display()
    {
        System.out.println("number: "+number);
        System.out.println("name: "+name);
        System.out.println("balance: "+balance);
    }
}
class Savings extends BankAccount
{
    Savings(int number,String name,double balance)
    {
        super(number,name,balance);
    }
    @Override
    public void display()
    {
        System.out.println("Account detials");
        super.display();
    }
}
class Current extends BankAccount
{
    Current(int number,String name,double balance)
    {
        super(number,name,balance);
    }
    @Override
    public void display()
    {
        System.out.println("Account detials");
        super.display();
    }
}
class BankingmanagementSystem
{
    static ArrayList<BankAccount> accounts=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    public static void createAccount()
    {
        System.out.print("Enter number: ");
        int number=sc.nextInt();
        sc.nextLine();
        for(BankAccount account:accounts)
        {
            if(account.number==number)
            {
                System.out.println("Account already exists");
                return;
            }
        }
        System.out.print("Enter name: ");
        String name=sc.nextLine();
        System.out.println("1.savings");
        System.out.println("2.current");
        int type=sc.nextInt();
        System.out.println("Enter balance: ");
        double balance=sc.nextDouble();
        if(number<0||name.trim().isEmpty()||balance<0)
        {
            System.out.println("Invalid details");
            return;
        }
        BankAccount account;
        if(type==1)
        {
            account=new Savings(number,name,balance);
        }
        else if(type==2)
        {
            account=new Current(number,name,balance);
        }
        else
        {
            System.out.println("Invalid input");
            return;
        }
        accounts.add(account);
        account.display();
    }
    public static void deposit()
    {
        try
        {
            System.out.println("Enter the number:");
        int number=sc.nextInt();
        sc.nextLine();
        BankAccount found=null;
        for(BankAccount account:accounts)
        {
            if(account.number==number)
            {
                found=account;
                break;
            }
        }
        if(found!=null)
        {
            System.out.println("Enter the amount:");
            double deposit=sc.nextDouble();
            found.depositmoney(deposit);
            System.out.println("Details updated");
            found.display();
        }
        else
        {
            System.out.println("Account not found");
        }
        }
        catch(Exception e)
        {
            System.out.println("Invalid Input");
        }
    }
    public static void withdraw()
    {
        try
        {
            System.out.println("Enter the number:");
            int number=sc.nextInt();
            BankAccount found=null;
            for(BankAccount account:accounts)
            {
                if(account.number==number)
                {
                    found=account;
                    break;
                }
            }
            System.out.println("Enter the money to withdraw:");
            double money=sc.nextDouble();
            found.withdrawmoney(money);
            found.display();
        }
        catch(Exception e)
        {
            System.out.println("Invalid input");
        }
    }
    public static void balance()
    {
        try
        {
            System.out.println("Enter the number:");
            int number=sc.nextInt();
            BankAccount found=null;
            for(BankAccount account:accounts)
            {
                if(account.number==number)
                {
                    found=account;
                    break;
                }
            }
            found.balancemoney();
        }
        catch(Exception e)
        {
            System.out.println("Invalid input");
        }
    }
    public static void transaction()
    {
        try
        {
            System.out.println("Enter the number:");
            int number=sc.nextInt();
            BankAccount found=null;
            for(BankAccount account:accounts)
            {
                if(account.number==number)
                {
                    found=account;
                    break;
                }
            }
            found.transactionmoney();
        }
        catch(Exception e)
        {
            System.out.println("Invalid input");
        }
    }
    public static void search()
    {
        try
        {
            System.out.println("Enter the number:");
            int number=sc.nextInt();
            BankAccount found=null;
            for(BankAccount account:accounts)
            {
                if(account.number==number)
                {
                    found=account;
                    break;
                }
            }
            found.display();
        }
        catch(Exception e)
        {
            System.out.println("Invalid input");
        }
    }
    public static void allaccount()
    {
        if(accounts.isEmpty())
        {
            System.out.println("No accounts found");
        }
        else
        {
            for(BankAccount account:accounts)
            {
                account.display();
            }
        }
    }
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);   
        int choice=0;
        do
        {
            try
            {
                System.out.println("1.create");
                System.out.println("2.deposit");
                System.out.println("3.Withdraw");
                System.out.println("4.check Balance");
                System.out.println("5.transaction History: ");
                System.out.println("6.Search Account: ");
                System.out.println("7.Display All account: ");
                System.out.println("8.Exit: ");
                choice=sc.nextInt();
                sc.nextLine();
                switch(choice)
                {
                    case 1:
                        createAccount();
                        break;
                    case 2:
                        deposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                    case 4:
                        balance();
                        break;
                    case 5:
                        transaction();
                        break;
                    case 6:
                        search();
                        break;
                    case 7:
                        allaccount();
                        break;
                    case 8:
                        System.out.println("Thankyou");
                        break;
                }
            }
            catch(Exception e)
            {
                System.out.println("Invalid input");
                break;
            }
        }while(choice!=8);
    }
}