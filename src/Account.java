public class Account {

    private int number;
    private double balance;
    private Client holder;

    public Account (int number, Client holder){
        this.number = number;
        this.balance = 0.0;
        this.holder = holder;
    }

    public int getNumber(){
        return number;
    }

    public double getBalance(){
        return balance;
    }

    public Client getHolder(){
        return holder;
    }

    public void deposit(double value){
        if(value > 0){
            balance += value;
            System.out.println("Deposit made sucessfully.");
        } else {
            System.out.println("Invalid value.");
        }
    }

    public void withdraw(double value){
        if (value > 0 && value <= balance){
            balance -= value;
            System.out.println("Withdraw carried out sucessfully.");
        } else {
            System.out.println("Unavailable funds.");
        }
    }

    public void transfer(Account destination, double value){
        if (value > 0 && value <= balance){
            this.balance -= value;
            destination.deposit(value);
            System.out.println("Transfer carried out sucessfully");
        } else {
            System.out.println("Invalid Transfer");
        }


    }

    public void displayData() {
        System.out.println("Account Holder: " + holder.getName());
        System.out.println("Account Number: " + number);
        System.out.println("Balance: R$" + balance);
    }
}

