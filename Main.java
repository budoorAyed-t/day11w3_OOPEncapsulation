import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();
    static Account account = new Account();
    static Account accountTransferTo = new Account();

    public static void main(String[] args) {

        // ACCOUNT CLASS
        accounts.add(new Account("1113326578", "Hadeel", 850000));
        accounts.add(new Account("1134288594", "Huda", 200));
        accounts.add(new Account("1108394775", "Ahmed", 40000));

        System.out.println("\t\tAT Bank");

        if (enterAccountInfo(1)){
            bankApp();
        }
        else {
            System.out.println("There is no account with the provided info. Please try again.");
        }

        System.out.println("\nEmployees:");
        // EMPLOYEE CLASS
        Employee e1 = new Employee("255612", "Ahmed", 3000);
        Employee e2 = new Employee("255418", "Khalid", 4000);
        Employee e3 = new Employee("255114", "Asmaa", 5000);

        System.out.println(e1.toString() + e2.toString() +e3.toString());
        System.out.println("Rise all salary by 10%:");
        System.out.println("Name: "+e1.getName()+". New salary: "+e1.raisedSalary(10)+". New annual salary: "+e1.getAnnualSalary());
        System.out.println("Name: "+e2.getName()+". New salary: "+e2.raisedSalary(10)+". New annual salary: "+e2.getAnnualSalary());
        System.out.println("Name: "+e3.getName()+". New salary: "+e3.raisedSalary(10)+". New annual salary: "+e3.getAnnualSalary());

    }

    static void bankApp() {
        int service = choice();
        switch(service){
            case 1:
                newBalancePrint(credit(amount()));;
                break;
            case 2:
                int amount = amount();
                if (availableAmount(amount)){
                    newBalancePrint(debit(amount));
                    debit(amount);
                }
                else {
                    lowBalancePrint();
                }
                break;
            case 3:
                int amountTO = amount();
                if (availableAmount(amountTO)){
                    if (enterAccountInfo(2)){
                        if (account.getID().equals(accountTransferTo.getID())){
                            System.out.println("Invalid account. Can`t transfer money to the same account.");
                        }
                        else{
                            newBalancePrint(transferTo(amountTO));
                        }
                    }
                    else{
                        System.out.println("Invalid account. Please try another account.");
                    }

                }
                else{
                    lowBalancePrint();
                }
                break;
        }
    }

    static boolean enterAccountInfo(int x){
        System.out.print("Enter account`s owner name: ");
        String name = input.next();
        name += input.nextLine();
        System.out.print("Enter account`s owner ID: ");
        String ID = input.next();
        ID += input.nextLine();

        return checkAccount(ID, name, x);
    }

    static int choice(){
        System.out.println("Services:\n1. Credit.\n2. Debit.\n3. Transfer.");
        int choose = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Enter your choice: ");
                choose = input.nextInt();
                if (choose >=1 && choose <=3) {
                    validInput = true;
                }
                else {
                    System.out.println("Your choice was not found; please choose another service.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input, only accepted integer numbers. Please try again.");
            }
        }
        return choose;
    }

    static int amount(){
        int amount = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Enter the amount: ");
                amount = input.nextInt();
                if (amount >=1) {
                    validInput = true;
                }
                else {
                    System.out.println("The entered amount is not valid; please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input, only accepted integer numbers. Please try again.");
            }
        }
        return amount;
    }

    static boolean checkAccount(String ID, String name, int x){ // x = 1 >> check the account want to sign in to. x = 2 >> check the account to transfer to.
        for (Account acc: accounts){
            if (acc.getID().equalsIgnoreCase(ID)){
                if (acc.getName().equalsIgnoreCase(name)){
                    if (x == 1) {account = acc;}
                    else {accountTransferTo = acc;}
                    return true;
                }
            }
        }
        return false;
    }

    static int credit(int x){
        creditPrint(x);
        account.setBalance((account.getBalance() + x));
        successPrint("CR");
        return account.getBalance();
    }

    static int debit(int x){
        debitPrint(x);
        account.setBalance((account.getBalance() - x));;
        successPrint("DR");
        return account.getBalance();
    }

    static boolean availableAmount(int x){
        return x <= account.getBalance();
    }

    static int transferTo(int x){
        transferToPrint(x);
        int balance = account.getBalance();
        account.setBalance(balance - x);
        successPrint("Transfer");
        accountTransferTo.setBalance(accountTransferTo.getBalance()+x);
        return account.getBalance();
    }

    static void transferToPrint(int x){
        System.out.println("Transfer "+x+" from: '"+account.getName()+"' to: '"+accountTransferTo.getName()+"'");
        System.out.println("-------------------- processing");
    }

    static void creditPrint(int x){
        System.out.println("Credit: "+x+" to '" + account.getName() +"' account.");
    }

    static void debitPrint(int x){
        System.out.println("Debit: "+x+" from '" + account.getName() +"' account.");
        System.out.println("-------------------- processing");
    }

    static void successPrint(String processName){
        System.out.println(processName + " process done successfully.");
    }

    static void newBalancePrint(int balance){
        System.out.println("The new balance: " + account.getBalance());
    }

    static void lowBalancePrint(){
        System.out.println("The balance is low. The process did not go through.\nBalance: "+account.getBalance());
    }
}