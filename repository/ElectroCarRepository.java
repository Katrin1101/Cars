package repository;

import interfaces.Repository;
import models.ElectroCar;

import java.util.*;

public class ElectroCarRepository implements Repository<ElectroCar, Integer> {
    private List<ElectroCar> savedCars = new ArrayList<>();

    //если электроавтомобиль уже есть, перезаписываем
    public ElectroCar save(ElectroCar entity) {
        deleteById(entity.idx);
        savedCars.add(entity);
        return entity;
    }

    //сохраняем коллекцию электромобилей
    public List<ElectroCar> saveAll(Collection<ElectroCar> entities) {
        for (ElectroCar car : entities) {
            deleteById(car.idx);
            savedCars.add(car);
        }
        return new ArrayList<>(entities);
    }

    //ищем электромобиля по айди
    public Optional<ElectroCar> findById(Integer id) {
        for (ElectroCar car : savedCars) {
            if (car.idx == id) {
                return Optional.of(car);
            }
        }
        return Optional.empty();
    }

    //удаляем по айди
    public void deleteById(Integer id) {
        Iterator<ElectroCar> iterator = savedCars.iterator();
        while (iterator.hasNext()) {
            ElectroCar car = iterator.next();
            if (car.idx == id) {
                iterator.remove();
                break;
            }
        }
    }

    //удаляем конкретный электроавтомобиль
    public void deleteAll(ElectroCar entity) {
        deleteById(entity.idx);
    }

    //количество машин
    public long count() {
        return savedCars.size();
    }

    //есть ли такой автомобиль
    public boolean existsById(Integer id) {
        for (ElectroCar car : savedCars) {
            if (car.idx == id) {
                return true;
            }
        }
        return false;
    }
}