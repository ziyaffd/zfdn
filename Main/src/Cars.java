public class Cars {
    private String brand;
    private String name;
    private int mileage;
    private String gearbox;

    public Cars(String brand, String name, int mileage, String gearbox) {
        this.brand = brand;
        this.name = name;
        this.mileage = mileage;
        this.gearbox = gearbox;
    }
    public Cars() {}

    public void setBrand(String brand){
        this.brand = brand;
    }
    public String getBrand(){
        return this.brand;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }

    public void setMileage(int mileage){
        this.mileage = mileage;
    }
    public int getMileage(){
        return this.mileage;
    }

    public void setGearbox(String gearbox){
        this.gearbox = gearbox;
    }
    public String getGearbox(){
        return this.gearbox;
    }
}
