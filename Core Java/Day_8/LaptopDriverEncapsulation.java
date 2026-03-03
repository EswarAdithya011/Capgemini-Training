package Day_8;

public class LaptopDriverEncapsulation {
    public static void main(String[] args) {
        LaptopEncapsulation laptop = new LaptopEncapsulation();

        // Setting values using setter methods
        laptop.setBrand("Dell");
        laptop.setModel("XPS 13");
        laptop.setPrice(999.99);

        // Getting values using getter methods
        System.out.println("Laptop Brand: " + laptop.getBrand());
        System.out.println("Laptop Model: " + laptop.getModel());
        System.out.println("Laptop Price: $" + laptop.getPrice());
    }
}
