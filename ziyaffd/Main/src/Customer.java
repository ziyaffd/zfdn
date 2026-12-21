package autosalon;

public class Customer {
    private String name;
    private int age;
    private double money;
    private boolean vip;

    public Customer(String name, int age, double money, boolean vip) {
        this.name = name;
        this.money = money;
        this.vip = vip;
        setAge(age);
    }

    public Customer() {
    }

    public void setName(String name) { this.name = name; }
    public String getName() { return this.name; }

    public void setAge(int age) {
        if (age < 18) {
            System.out.println("Customer must be 18 or older!");
        } else {
            this.age = age;
        }
    }
    public int getAge() { return this.age; }

    public void setMoney(double money) { this.money = money; }
    public double getMoney() { return this.money; }

    public void setVip(boolean vip) { this.vip = vip; }
    public boolean isVip() { return this.vip; }

    public boolean canBuy(double price) {
        return this.money >= price;
    }

    public void addMoney(double amount) {
        this.money += amount;
        if (this.money >= 100000) {
            this.vip = true;
        }
    }

    public void printInfo() {
        System.out.println(name + ", age " + age + ", money $" + money + ", vip: " + vip);
    }
}
