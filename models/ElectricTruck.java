package models;

import interfaces.ElectricTruckable;

public class ElectricTruck extends ElectroCar implements ElectricTruckable{
    int loadCapacity;
    int maxCapacity;
    public ElectricTruck(int year, int horsePower, String brand, int batteryCapacity, boolean move, int idx, int maxCapacity) {
        super(year, horsePower, brand,batteryCapacity ,move, idx);
        System.out.println("загрузка на"+loadCapacity);
    }

    public void setLoadCapacity(int loadCapacity) {
        this.loadCapacity = loadCapacity;
    }
    
}
