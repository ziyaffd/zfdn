public class Main {
    public static void main(String[] args) {
        Cars toyota = new Cars("Toyota", "Corola", 75000, "Manual");
        System.out.println(toyota.getBrand());
        System.out.println(toyota.getName());
        System.out.println(toyota.getMileage() + "km");
        System.out.println(toyota.getGearbox());
        System.out.println("____");

        Cars chevrolet = new Cars("Chevrolet", "Tahoe", 55000, "Automatic");
        System.out.println(chevrolet.getBrand());
        System.out.println(chevrolet.getName());
        System.out.println(chevrolet.getMileage() + "km");
        System.out.println(chevrolet.getGearbox());
    }
}