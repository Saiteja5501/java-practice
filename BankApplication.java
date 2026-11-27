
class BankAccount{
    private long accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(long accountNumber,String accountHolderName,double balance){
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }
    public long getNumber(){
        return accountNumber;
    }
    public String getName(){
        return accountHolderName;
    }
    public double getBalance(){
        return balance;
    }
    public void setNumber(long accountNumber){
        this.accountNumber=accountNumber;
    }
    public void setName(String accountHolderName){
        this.accountHolderName=accountHolderName;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }
}
public class BankApplication {
    public static void main(String[] args){
    BankAccount b=new BankAccount(0,"",0.0);
        b.setNumber(12345678);
        b.setName("saiteja");
        b.setBalance(50000);
        System.out.println(b.getNumber());
        System.out.println(b.getName());
        System.out.println(b.getBalance());
        System.out.println("..........");
        b.setBalance(60000);
        System.out.println(b.getNumber());
        System.out.println(b.getName());
        System.out.println(b.getBalance());

    }
    
}
