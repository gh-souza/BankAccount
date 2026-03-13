import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    public Account createAccount (String name, String cpf){
        Client client = new Client(name, cpf);
        int accountNumber = accounts.size() + 1;
        Account account = new Account(accountNumber, client);
        accounts.add(account);

        return account;
    }

    public Account searchAccount (int number){
        for (Account c  : accounts){
            if (c.getNumber() == number) {
                return c;
            }
        }

        return null;
    }

    public void listAccounts(){
        for(Account c : accounts){
            c.displayData();
            System.out.println("-----------------");
        }
    }
}
