package repository;

import interfaces.Repository;
import models.Car;
import java.util.*;

public class CarRepository implements Repository<Car, Integer> {
    private List<Car> saveCars = new ArrayList<>();

    //перезапись машины, если такая уже есть
    public Car save(Car entity) {
        deleteById(entity.idx);
        saveCars.add(entity);
        return entity;
    }

    //сохраняем несколько машин, перезаписываем, если такие уже есть
    public List<Car> saveAll(Collection<Car> entities) {
        for (Car car:entities) {
            deleteById(car.idx);
            saveCars.add(car);
        }
        return new ArrayList<>(entities);
    }

    //поиск машины по айди
    public Optional<Car> findById(Integer id) {
    for (Car car:saveCars) {
        if (car.idx == id) {
        return Optional.of(car);
            }
        }
    return Optional.empty();
    }

    //удаляем по айди
    public void deleteById(Integer id) {
        saveCars.removeIf(c -> c.idx == id);
    }

    //удаляем конкретную машину
    public void deleteAll(Car entity) {
        saveCars.removeIf(c -> c.idx == entity.idx);
    }

    //сколько машин в репозитории
    public long count() {
        return saveCars.size();
    }

    //проверка, есть ли машина в листе
    public boolean existsById(Integer id) {
        return saveCars.stream().anyMatch(c -> c.idx == id);
    }
}
