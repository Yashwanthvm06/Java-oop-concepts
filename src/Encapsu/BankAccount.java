package Encapsu;

public class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    private double balance;
    public void setbal(double bal){
if(bal>0)
{
    this.balance=bal;
}
    }
    public double getbal(){
        return balance;
    }
    public void setaccno(String n){
this.accountNumber=n;
    }
    public String getaccno(){
return accountNumber;
    }
    public void setacname(String name){
this.accountHolderName=name;
    }
    public String getacnmae(){
return accountHolderName;
    }
    public void deposity(double deposit)
    {
        if(deposit>0)
        {
            balance+=deposit;
        }
    }
    public void withdraw(double withdraw){
        if(balance<0)
        {
            System.out.println("can't be withdrawn");
        }
        balance-=withdraw;
    }
}
