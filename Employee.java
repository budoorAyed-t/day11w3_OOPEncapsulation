public class Employee {
    private String ID;
    private String name;
    private int salary;

    public Employee(){

    }
    public Employee(String ID, String name, int salary){
        this.ID = ID;
        this.name = name;
        this.salary = salary;
    }

    public int getAnnualSalary(){
        return salary*12;
    }

    public int raisedSalary(int percent){
        double addSalary = salary*((double)percent/100);
        salary = salary + (int) addSalary;
        return salary;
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

    public void setSalary(int salary){
        this.salary = salary;
    }
    public int getSalary(){
        return salary;
    }

    public String toString(){
        return String.format("-------------------------------%n" +
                "|Name: %-23s|%n" +
                "|ID: %-25s|%n" +
                "|Salary: %-21s|%n" +
                "|Annual salary: %-14s|%n" +
                "-------------------------------%n", name, ID, salary, getAnnualSalary());
    }

}

