import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n=== BANKING MENU ===");
            System.out.println("1 - Create Account");
            System.out.println("2 - Deposit");
            System.out.println("3 - Withdraw");
            System.out.println("4 - Transfer");
            System.out.println("5 - List Accounts");
            System.out.println("0 - Exit");
            System.out.println("Choose an Option: ");

            int option = sc.nextInt();

            switch (option) {
                case 1:
                    sc.nextLine();
                    System.out.println("Name: ");
                    String name = sc.nextLine();
                    System.out.println("CPF: ");
                    String cpf = sc.nextLine();
                    Account newAccount = bank.createAccount(name, cpf);
                    System.out.println("\nAccount created! \nNumber: " + newAccount.getNumber());
                    break;

                case 2:
                    System.out.println("Account number: ");
                    int an = sc.nextInt();
                    Account c = bank.searchAccount(an);

                    if(c != null){
                        System.out.println("Deposit value: ");
                        c.deposit(sc.nextDouble());
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 3:
                    System.out.println("Account number: ");
                    c = bank.searchAccount(sc.nextInt());

                    if (c != null){
                        System.out.println("Withdraw value: ");
                        c.withdraw(sc.nextDouble());
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                case 4:
                    System.out.println("Source Account: ");
                    Account source = bank.searchAccount(sc.nextInt());
                    System.out.println("Destination Account: ");
                    Account destination = bank.searchAccount(sc.nextInt());

                    if(source != null && destination != null){
                        System.out.println("Value: ");
                        source.transfer(destination, sc.nextDouble());
                    } else {
                        System.out.println("Invalid Account.");
                    }
                    break;

                case 5:
                    System.out.println("");
                    bank.listAccounts();
                    break;

                case 0:
                    System.out.println("Leaving...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção Inválida.");
            }
        }

    }
}