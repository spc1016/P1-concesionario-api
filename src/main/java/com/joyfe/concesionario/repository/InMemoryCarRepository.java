package com.joyfe.concesionario.repository;

import com.joyfe.concesionario.model.Car;
import com.joyfe.concesionario.model.Dealership;
import com.joyfe.concesionario.model.FuelType;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCarRepository implements CarRepository {

    private final Map<Long, Car> cars = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId(){
        return  sequence.incrementAndGet();
    }

    @Override
    public List<Car> findByFuel(FuelType fuelType){
        return cars.values().stream()
                .filter(car -> car.fuelType() == fuelType)
                .toList();
    }

    @Override
    public List<Car> findByYear(int year){
        return cars.values().stream()
                .filter(car -> car.year() == year)
                .toList();
    }

    @Override
    public Optional<Car> findByLicensePlate(String licensePlate) {
        if (licensePlate == null) {
            return Optional.empty();
        }
        String normalized = licensePlate.strip();
        return cars.values().stream()
                .filter(car -> car.licensePlate() != null && car.licensePlate().strip().equalsIgnoreCase(normalized))
                .findFirst();
    }

    @Override
    public Car save(Car car){
        cars.put(car.id(), car);
        return car;
    }

    @Override
    public Optional<Car> findById(Long id) {
        return Optional.ofNullable(cars.get(id));
    }

    @Override
    public List<Car> findAll() {
        return cars.values().stream()
                .sorted(Comparator.comparing(Car::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return cars.remove(id) != null;
    }

    @Override
    public int count() {
        return cars.size();
    }
}
