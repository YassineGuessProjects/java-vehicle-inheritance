package Lab23;
// Yasine Guessous
// 0901247
public class Vehicle {

    private String brand;
    private int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

        public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
         this.brand = brand;
    }

    public int getYear() {
            return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void displayVehicleInfo() {
         System.out.println("Manufacturing Year: " + year);
           System.out.println();
          System.out.println("Vehicle Brand: " + brand);
                     System.out.println();
    }

                public void startEngine() {
        System.out.println("The vehicle engine is starting...");
    }
}
