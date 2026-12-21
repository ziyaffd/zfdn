package autosalon;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Cars toyota = new Cars("Toyota", "Corola", 75000, "Manual", 18500, false);
        toyota.printInfo();

        Cars chevrolet = new Cars("Chevrolet", "Tahoe", 55000, "Automatic", 52000, false);
        chevrolet.printInfo();

        Cars hyundai = new Cars();
        hyundai.setBrand("Hyundai");
        hyundai.setName("Elantra");
        hyundai.setMileage(120000);
        hyundai.setGearbox("Automatic");
        hyundai.setPrice(14000);
        hyundai.printInfo();
        System.out.println("____");

        Salesperson seller = new Salesperson("Aigerim", 3, 0, true);
        seller.printInfo();

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter money: ");
        double money = scanner.nextDouble();

        Customer customer = new Customer();
        customer.setName(name);
        customer.setAge(age);
        customer.setMoney(money);
        customer.printInfo();
        System.out.println("____");

        System.out.println("Before:");
        toyota.printInfo();
        toyota.setPrice(17000);
        toyota.setMileage(-100);
        toyota.setMileage(80000);
        System.out.println("After:");
        toyota.printInfo();
        System.out.println("____");

        toyota.drive(500);
        System.out.println("Toyota is old: " + toyota.isOld());
        System.out.println("Hyundai is old: " + hyundai.isOld());
        System.out.println("Seller level: " + seller.getLevel());

        Cars[] cars = {toyota, chevrolet, hyundai};

        for (int i = 0; i < cars.length; i++) {
            if (!cars[i].isSold() && customer.canBuy(cars[i].getPrice())) {
                System.out.println(customer.getName() + " buys " + cars[i].getName());
                cars[i].sell();
                seller.addSale(cars[i].getPrice());
                customer.setMoney(customer.getMoney() - cars[i].getPrice());
            } else {
                System.out.println(customer.getName() + " doesn't have enough money for " + cars[i].getName());
            }
        }
        customer.addMoney(100000);
        toyota.printInfo();
        seller.printInfo();
        customer.printInfo();
        System.out.println("____");

        double sum = 0;
        for (int i = 0; i < cars.length; i++) {
            cars[i].printInfo();
            sum += cars[i].getPrice();
        }
        System.out.println("Average price: $" + sum / cars.length);
        System.out.println("Total cars created: " + Cars.getCount());
    }
}