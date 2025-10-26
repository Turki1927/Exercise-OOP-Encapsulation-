public class Main {
    public static void main(String[] args) {

        System.out.println("**************************q1******************");

        Account acc1 = new Account("A101", "Turki", 5000);
        Account acc2 = new Account("A102", "Sami", 3000);
        Account acc3 = new Account("A103", "Omar", 1000);

        System.out.println("Account information before transactions");
        System.out.println(acc1.toString());
        System.out.println(acc2.toString());
        System.out.println(acc3.toString());


        acc1.credit(1000);
        acc2.debit(500);
        acc3.credit(2000);


        acc1.transfeTo(acc2, 2000);
        acc2.transfeTo(acc3, 1000);


        System.out.println("Account information after transactions");
        System.out.println(acc1.toString());
        System.out.println(acc2.toString());
        System.out.println(acc3.toString());

        System.out.println("**************************q2******************");


        Employee emp1 = new Employee("E101", "Ahmed", 20000);
        Employee emp2 = new Employee("E102", "Laila", 10000);
        Employee emp3 = new Employee("E103", "Hassan", 14000);

        System.out.println("Employee information before salary raise:");
        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
        System.out.println(emp3.toString());

        emp1.raisedSalary(10);
        emp2.raisedSalary(15);
        emp3.raisedSalary(5);


        System.out.println("Employee information after salary raise:");
        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
        System.out.println(emp3.toString());


        System.out.println("Annual salaries:");
        System.out.println(emp1.getName() + " annual salary: " + emp1.getAnnualSalary());
        System.out.println(emp2.getName() + " annual salary: " + emp2.getAnnualSalary());
        System.out.println(emp3.getName() + " annual salary: " + emp3.getAnnualSalary());







    }
}