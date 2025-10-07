package models;

import interfaces.Truckable;

public class Truck extends Car implements Truckable {

    int loadCapacity;
    int maxCapacity;
    public Truck(int year, int horsePower, String brand, int loadCapacity,boolean move, int idx) {
        super(year, horsePower, brand, move, 1);
            this.loadCapacity = loadCapacity;
    }
    @Override
    public void drive(){
        System.out.println(brand);
}
    public void stop () {System.out.println(brand+" остановка");}

    public void setLoadCapacity(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    
}




