public class Account {
    private String ID;
    private String name;
    private int balance = 0;

    public Account(){

    }
    public Account(String ID, String name, int balance){
        this.ID = ID;
        this.name = name;
        this.balance = balance;
    }

    public int credit(int x){
        balance += x;
        return balance();
    }

    public int debit(int x){
        balance += x;;
        return balance();
    }

    public int transferTo(int x, Account account){
        balance -= x;
        account.setBalance(account.getBalance()+x);
        return balance;
    }

    public void setID(String ID){
        this.ID = ID;
    }
    public String getID(){
        return ID;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public void setBalance(int balance){
        this.balance = balance;
    }
    public int getBalance(){
        return balance;
    }

    public String toString(){
        return String.format("Name: %s%nID: %s%nAccount balance: %d%n", name, ID, balance);
    }
}
