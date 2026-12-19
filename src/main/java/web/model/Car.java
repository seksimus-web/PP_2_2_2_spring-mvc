package web.model;

public class Car {

    private String model;
    private String number;
    private String color;

    public Car(String model, String number, String color) {
        this.model = model;
        this.number = number;
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
