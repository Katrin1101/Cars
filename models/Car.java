package models;

import interfaces.Carable;

public abstract class Car implements Carable{
        int year;
        int horsePower;
        public String brand;
        boolean move;
        public int idx;

        public Car (int year, int horsePower, String brand, boolean move, int idx){
            this.year = year;
            this.horsePower = horsePower;
            this.brand = brand;
            this.move = move;
            this.idx = idx;
        }
        public abstract void drive(); //{System.out.println(brand+" едет");}
        public abstract void stop (); //{System.out.println(brand+" остановка");}

}

