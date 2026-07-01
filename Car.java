import java.lang.*;
public class Car {

    private String model;
    private String color;
    private int year;
    private double price;
    private String engineType;

    public Car(String model, String color, int year, double price, String engineType) {
        this.model = model;
        this.color = color;
        this.year = year;
        this.price = price;
        this.engineType = engineType;
    }

  
    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    public String getEngineType() {
        return engineType;
    }

    public void displayCarInfo() {
        System.out.println("Car Model: " + model);
        System.out.println("Car Color: " + color);
        System.out.println("Car Year: " + year);
        System.out.println("Car Price: taka" + price);
        System.out.println("Car Engine Type: " + engineType);
        System.out.println("----------------------------");
    }
}
