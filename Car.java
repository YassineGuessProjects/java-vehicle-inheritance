package Lab23;
// Yasine Guessous
// 0901247
public class Car extends Vehicle {

    private String model;

    public Car(String brand, int year, String model) {
        super(brand, year);
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void displayModel() {
        System.out.println("Car Model: " + model);
        System.out.println();
    }

    @Override
    public void startEngine() {
        System.out.println("The engine of the " + getYear() + " "
                + getBrand() + " " + model + " is starting...");
    }
}

    

