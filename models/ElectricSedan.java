package models;

import interfaces.ElectricSedanable;

public class ElectricSedan extends ElectroCar implements ElectricSedanable {
    int powerfull;
    public ElectricSedan(int year, int horsePower, String brand, int batteryCapacity, boolean move, int idx, int powerfull) {
        super(year, horsePower, brand,batteryCapacity ,move, idx);
    }
    public void powerfull(int powerfull) {
        if (powerfull < 400);
        System.out.println("Ужас! Мало мощности!");
        }

    }

