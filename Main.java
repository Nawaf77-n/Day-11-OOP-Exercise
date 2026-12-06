import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        Account a1 = new Account("1101101101", "Nawaf" , 5000);
        Account a2 = new Account("1201201201", "Sarah", 6000);
//        Account a3 = new Account("1301301301", "Saleh", 7000);
        Account a3 = new Account();

        a3.setId("1301301301");
        a3.setName("Saleh");
        a3.setBalance(7000);

        System.out.println(a1.getName() + "\nEnter amount of money you want to deposit");
        int deposit = input.nextInt();
        a1.credit(deposit);

        System.out.println(a2.getName() + "\nEnter amount of money you want to deposit");
        int deposit1 = input.nextInt();
        a2.credit(deposit1);

        System.out.println(a3.getName() + "\nEnter amount of money you want to deposit");
        int deposit2 = input .nextInt();
        a3.credit(deposit2);

        System.out.println(a1.getName() + "\nDo you want to withdraw money");
        input.nextLine();
        String choiceA1 = input.nextLine();

        if (choiceA1.equalsIgnoreCase("yes")) {
            System.out.println("how much you want to withdraw");
            int withdrawAmountA1 = input.nextInt();
            a1.debit(withdrawAmountA1);
        }

        System.out.println(a2.getName() + "\nDo you want to withdraw money");
        input.nextLine();
        String choiceA2 = input.nextLine();

        if (choiceA2.equalsIgnoreCase("yes")) {
            System.out.println("how much you want to withdraw");
            int withdrawAmountA2 = input.nextInt();
            a1.debit(withdrawAmountA2);
        }

        System.out.println(a3.getName() + "\nDo you want to withdraw money");
        input.nextLine();
        String choiceA3 = input.nextLine();

        if (choiceA3.equalsIgnoreCase("yes")) {
            System.out.println("how much you want to withdraw");
            int withdrawAmountA3 = input.nextInt();
            a1.debit(withdrawAmountA3);
        }





        a1.transferTo(a2, 5000);

        a2.transferTo(a1, 3000);

        a3.transferTo(a2, 4000);




        System.out.println(a1.toString());
        System.out.println("-----------------");
        System.out.println(a2.toString());
        System.out.println("-----------------");
        System.out.println(a3.toString());


        System.out.println("-----------------------------------------------\n----------------- new system ----------------- \n-----------------------------------------------");

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.setId("111111111");
        e1.setName("Fatima");
        e1.setSalary(12000);

        e2.setId("22222222");
        e2.setName("Ali");
        e2.setSalary(10000);

        e3.setId("33333333");
        e3.setName("Salman");
        e3.setSalary(15000);

        System.out.println(e1.toString());
        System.out.println("-----------------");
        System.out.println(e2.toString());
        System.out.println("-----------------");
        System.out.println(e3.toString());
    }
}