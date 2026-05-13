package Tema7;

public class Main {

        public static void main(String[] args) {

            // E1 - Caine
            System.out.println("E1 - Caine");

            Dog dog1 = new Dog("Balaur", 3);
            Dog dog2 = new Dog("Kira", 5);

            dog1.bark();
            System.out.println(dog1.name + " are " + dog1.getAgeInHumanYears() + " ani in ani de om");

            dog2.bark();
            System.out.println(dog2.name + " are " + dog2.getAgeInHumanYears() + " ani in ani de om");

            // E2- Cont bancar
            System.out.println("\n E2 - Cont bancar");

            BankAccount cont = new BankAccount("Mircea", 500);
            cont.displayBalance();
            cont.deposit(300);
            cont.deposit(200);
            cont.withdraw(400);
            cont.withdraw(1000);
            cont.displayBalance();

            //E3 - Temperatura
            System.out.println("\nE3 - Temperatura");

            Temperature temp = new Temperature(100);
            System.out.println(temp.celsius + "°C = " + temp.toFahrenheit() + "°F");
            System.out.println(temp.celsius + "°C = " + temp.toKelvin() + " K");

            Temperature temp2 = new Temperature(0);
            System.out.println(temp2.celsius + "°C = " + temp2.toFahrenheit() + "°F");
            System.out.println(temp2.celsius + "°C = " + temp2.toKelvin() + " K");

            // E4 - Angajat
            System.out.println("\nE4 - Angajat");

            Employee emp1 = new Employee("Mircea Navog", 4000);
            Employee emp2 = new Employee("Raluca Matoiu", 5500);

            System.out.println(emp1.name + " → Salariu initial: " + emp1.getSalary() + " RON");
            System.out.println(emp2.name + " → Salariu initial: " + emp2.getSalary() + " RON");

            emp1.increaseSalary(10);

            System.out.println(emp1.name + " → Salariu final: " + emp1.getSalary() + " RON");
            System.out.println(emp2.name + " → Salariu final: " + emp2.getSalary() + " RON");

            //E5 - Cos de cumparaturi
            System.out.println("\nE5 - Cos de cumparaturi");

            ShoppingCart cart = new ShoppingCart();
            cart.addProduct(150.0);
            cart.addProduct(89.99);
            cart.addProduct(45.50);
            cart.removeProduct(89.99);
            cart.removeProduct(500.0);
            System.out.println("Total final în coș: " + cart.getTotal() + " RON");
        }
    }

