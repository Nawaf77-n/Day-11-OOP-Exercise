public class Employee {
    private String id;
    private String name;
    private int salary;

    public void setId (String id) {
        this.id = id;
    }
    public String getId () {
        return id;
    }

    public void setName (String name) {
        this.name = name;
    }
    public String getName () {
        return name;
    }

    public void setSalary (int salary) {
        this.salary = salary;
    }
    public int getSalary () {
        return salary;
    }

    public int getAnnualSalary () {
       return getSalary() * 12;
    }

    public int raisedSalay (int percent) {
        double raiseAmount = salary * (percent / 100);
        salary = (int) (salary + raiseAmount);
        return salary;       //add a raisedAmount variable then add that to the salary
    }


    public String toString () {
        return "Your ID is: " + getId() +
                "\nYour Name is: " + getName() +
                "\nYour Salary is: " + getSalary() +
                "\nYour Annual Salary is: " + getAnnualSalary() +
                "\nYour raised Salary is: " + raisedSalay(5);

    }
}
