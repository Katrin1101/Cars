import repository.CarRepository;
import repository.ElectroCarRepository;
import java.util.*;

import models.Car;
import models.ElectroCar;
import models.Sedan;
import models.Truck;

public class Main {
    public static void main(String[] args){
        
        CarRepository carRepo = new CarRepository();
        ElectroCarRepository electroRepo = new ElectroCarRepository();
        Sedan sedan1 = new Sedan(2015, 1, "Toyota", 160, true, 7);
        Sedan sedan2 = new Sedan(2020, 2, "Porsche", 255, false, 9);
        ElectroCar electro1 = new ElectroCar(2020, 100, "Тесла", 400, true, 7654);
        Truck truck1 = new Truck(2019, 80, "BMW", 200, false, 87);
        
        System.out.println("Сохраняем машины в репозитории:");
        carRepo.save(sedan1);
        carRepo.save(sedan2);
        carRepo.save(truck1);
        electroRepo.save(electro1);
        
        System.out.println("В обычном репозитории машин: " + carRepo.count());
        System.out.println("В репозитории электромашин: " + electroRepo.count());
        System.out.println();
        
        System.out.println("Ищем машину с номером 1:");
        Optional<Car> foundCar = carRepo.findById(1);
        if (foundCar.isPresent()) {
            Car car = foundCar.get();
            System.out.println("Нашли машину: " + car.brand);
        } else {
            System.out.println("Такой машины нет :((");
        }
        System.out.println();
        
        System.out.println("Есть ли машина с номером 1: " + carRepo.existsById(1));
        System.out.println("Есть ли машина с номером 999: " + carRepo.existsById(999));
        System.out.println();
        
        System.out.println("Сохраняем несколько машин сразу:");
        List<Car> newCars = new ArrayList<>();
        newCars.add(new Sedan(2021, 3, "Honda", 180, true, 5));
        newCars.add(new Sedan(2022, 4, "Ford", 200, false, 6));
        carRepo.saveAll(newCars);
        System.out.println("Теперь машин в репозитории: " + carRepo.count());
        System.out.println();
        
        System.out.println("Обновляем машину с номером 1:");
        Sedan newSedan = new Sedan(2023, 1, "Toyota", 170, true, 8);
        carRepo.save(newSedan);
        System.out.println("Машина обновлена");
        System.out.println();
        
        System.out.println("Удаляем машину с номером 3:");
        carRepo.deleteById(3);
        System.out.println("Машин после удаления: " + carRepo.count());
        System.out.println();
        
        System.out.println("Удаляем машину:");
        carRepo.deleteAll(sedan2);
        System.out.println("Машин после удаления: " + carRepo.count());
        System.out.println();
        
        //электроавтомобили
        System.out.println("Добавляем еще один электравтомобиль:");
        ElectroCar electro2 = new ElectroCar(2023, 101, "Nissan", 350, false, 8000);
        electroRepo.save(electro2);
        System.out.println("Электроавтомобилей теперь: " + electroRepo.count());
        
        System.out.println("Ищем электроавтомобиль с номером 100:");
        Optional<ElectroCar> foundElectro = electroRepo.findById(100);
        if (foundElectro.isPresent()) {
            ElectroCar electro = foundElectro.get();
            System.out.println("Нашли электроавтомобиль: " + electro.brand);
        }
        System.out.println();
        
        System.out.println("Удаляем электроавтомобиль с номером 101:");
        electroRepo.deleteAll(electro2);
        System.out.println("Электроавтомобилей после удаления: " + electroRepo.count());
        System.out.println();
        
        System.out.println("Состояние машин:");
        System.out.println("Седаны:");
        sedan1.drive();
        sedan1.stop();
        sedan2.drive();
        sedan2.stop();
        
        System.out.println("Грузовики:");
        truck1.drive();
        
        System.out.println("Электроавтомобили:");
        electro1.drive();
        System.out.println();
        
        System.out.println("итого:");
        System.out.println("Обычных машин: " + carRepo.count());
        System.out.println("Электроавтомобилей: " + electroRepo.count());
        System.out.println();
        
        System.out.println("Ищем машину с номером 999:");
        Optional<Car> noCar = carRepo.findById(999);
        if (noCar.isPresent()) {
            System.out.println("Такой машины нет :(");
        }
        System.out.println();
        
        System.out.println("Номера машин в репозиториях:");
        System.out.print("В обычном репозитории: ");
        for (int i = 1; i <= 10; i++) {
            if (carRepo.existsById(i)) {
                System.out.print(i + " ");
            }
        }
        
        System.out.println("\nВ репозитории электромобилей: ");
        for (int i = 1; i <= 110; i++) {
            if (electroRepo.existsById(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println("\n");
    }
}
