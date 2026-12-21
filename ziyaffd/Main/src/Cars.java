package autosalon;

public class Cars {
    private String brand;
    private String name;
    private int mileage;
    private String gearbox;
    private double price;
    private boolean sold;

    private static int count = 0;

    public Cars(String brand, String name, int mileage, String gearbox, double price, boolean sold) {
        this.brand = brand;
        this.name = name;
        this.gearbox = gearbox;
        this.sold = sold;
        setMileage(mileage);
        setPrice(price);
        count++;
    }

    public Cars() {
        count++;
    }

    public void setBrand(String brand) { this.brand = brand; }
    public String getBrand() { return this.brand; }

    public void setName(String name) { this.name = name; }
    public String getName() { return this.name; }

    public void setMileage(int mileage) {
        if (mileage < 0) {
            System.out.println("Mileage can't be negative!");
        } else {
            this.mileage = mileage;
        }
    }
    public int getMileage() { return this.mileage; }

    public void setGearbox(String gearbox) { this.gearbox = gearbox; }
    public String getGearbox() { return this.gearbox; }

    public void setPrice(double price) { this.price = price; }
    public double getPrice() { return this.price; }

    public void setSold(boolean sold) { this.sold = sold; }
    public boolean isSold() { return this.sold; }

    public boolean isOld() {
        return this.mileage > 100000;
    }

    public void drive(int km) {
        if (km > 0) {
            this.mileage += km;
        }
    }

    public void sell() {
        this.sold = true;
    }

    public void printInfo() {
        System.out.println(brand + " " + name + ", " + mileage + "km, " + gearbox + ", $" + price + ", sold: " + sold);
    }

    public static int getCount() {
        return count;
    }
}
