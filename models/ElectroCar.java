package models;

import interfaces.ElectroCarable;

public class ElectroCar extends Car implements ElectroCarable{

    int batteryCapacity;
    int charge;

    public void charge() {
            System.out.println("Машина на зарядке");
    }

    public ElectroCar(int year, int horsePower, String brand, int batteryCapacity, boolean move, int idx) {
        super(year, horsePower, brand, move, idx);
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void drive() {
        System.out.println("тесла едет");
    }
    @Override
    public void stop () {
        System.out.println(brand+" остановка");
    }
    @Override
        public void charge(int batteryCapacity){
        System.out.println(brand+ " заряжен на:"+ batteryCapacity + "% " + "Едет " );
    }

}
