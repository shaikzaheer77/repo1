package com.example.demo.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cars {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String model;
    private long price;
    private int seating;
    private double mileage;

   
    public Cars() {}


    public Cars(String name, String model, int price, int seating, double mileage) {
        this.name = name;
        this.model = model;
        this.price = price;
        this.seating = seating;
        this.mileage = mileage;
    }

   
    public Cars(long id, String name, String model, int price, int seating, double mileage) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.price = price;
        this.seating = seating;
        this.mileage = mileage;
    }


    @Override
    public String toString() {
        return "Cars{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", seating=" + seating +
                ", mileage=" + mileage +
                '}';
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getSeating() {
        return seating;
    }

    public void setSeating(int seating) {
        this.seating = seating;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }
}
