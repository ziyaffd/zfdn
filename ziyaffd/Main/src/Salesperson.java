package autosalon;

public class Salesperson {
    private String name;
    private int experience;
    private double totalSales;
    private boolean working;

    public Salesperson(String name, int experience, double totalSales, boolean working) {
        this.name = name;
        this.experience = experience;
        this.totalSales = totalSales;
        this.working = working;
    }

    public Salesperson() {
    }

    public void setName(String name) { this.name = name; }
    public String getName() { return this.name; }

    public void setExperience(int experience) {
        if (experience < 0) {
            System.out.println("Experience can't be negative!");
        } else {
            this.experience = experience;
        }
    }
    public int getExperience() { return this.experience; }

    public void setTotalSales(double totalSales) { this.totalSales = totalSales; }
    public double getTotalSales() { return this.totalSales; }

    public void setWorking(boolean working) { this.working = working; }
    public boolean isWorking() { return this.working; }

    public String getLevel() {
        if (this.experience < 2) {
            return "Junior";
        } else if (this.experience < 5) {
            return "Middle";
        }
        return "Senior";
    }

    public void addSale(double price) {
        if (this.working) {
            this.totalSales += price;
        }
    }

    public void printInfo() {
        System.out.println(name + ", " + getLevel() + ", sales $" + totalSales + ", working: " + working);
    }
}
