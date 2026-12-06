public class Account {

    private String id;
    private String name;
    private int balance = 0;

    public Account() {

    }

    public Account (String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public Account (String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setId (String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }

    public void setName (String name) {
        this.name = name;
    }
    public String getName () {
        return name;
    }

    public void setBalance (int balance) {
        this.balance = balance;
    }
    public int getBalance() {
        return balance;
    }

    public int credit (int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited money: " + amount);
        }
        else {
            System.out.println("You should deposit more than 0");
        }
        return balance;
    }

    public int debit (int amount) {
        if (amount > balance) {
            System.out.println("You don't have enough money");
        } else if (amount <= 0) {
            System.out.println("Enter money more than 0");
        } else {
            balance -= amount;
        }
        return amount;
    }

//    public void transferTo (Account another, int amount) {
//        if (amount <= balance) {
//            another.balance += amount;
//            System.out.println("You transferred: " + amount + " to " + another.getName());
//        }
//        else {
//            System.out.println("You don't have enough money");
//        }
//    }

    public int transferTo (Account another, int amount) {
        if (amount <= balance) {
            another.balance += amount;
        }
        else {
            System.out.print("your balance is not enough to make this transfer ");
        }
        return another.getBalance();
    }

    public String toString() {
        return "ID is: " + getId() +
                "\nyour name is: " + getName() +
                "\nYour balance is: " + getBalance();
    }



}
