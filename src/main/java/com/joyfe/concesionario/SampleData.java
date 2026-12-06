package com.joyfe.concesionario;

import com.joyfe.concesionario.model.Car;
import com.joyfe.concesionario.model.Dealership;
import com.joyfe.concesionario.model.DealershipType;
import com.joyfe.concesionario.model.FuelType;
import com.joyfe.concesionario.repository.CarRepository;
import com.joyfe.concesionario.repository.DealershipRepository;

import java.time.LocalDate;

// Datos de ejemplo que se cargan al arrancar: 5 concesionarios y 8 coches.
// El concesionario 5 ("Sol Motores") se deja sin coches para probar el DELETE con 204.
public final class SampleData {

    private SampleData() {
    }

    public static void load(CarRepository cars, DealershipRepository dealerships) {
        Dealership d1 = dealerships.save(new Dealership(dealerships.nextId(), "AutoMadrid Centro", "Madrid", "Calle de Alcalá 120", "912345678", 50, DealershipType.OFFICIAL, LocalDate.of(2015, 3, 10), true));
        Dealership d2 = dealerships.save(new Dealership(dealerships.nextId(), "MotorSur", "Sevilla", "Av. de Andalucía 45", "954123456", 35, DealershipType.MULTIBRAND, LocalDate.of(2018, 7, 22), true));
        Dealership d3 = dealerships.save(new Dealership(dealerships.nextId(), "Ocasión Norte", "Bilbao", "Gran Vía 80", "944987654", 20, DealershipType.USED, LocalDate.of(2021, 11, 5), false));
        Dealership d4 = dealerships.save(new Dealership(dealerships.nextId(), "Concesionario Alcalá", "Madrid", "Calle de Alcalá 402", "945962304", 65, DealershipType.MULTIBRAND, LocalDate.of(2002, 2, 17), true));
        dealerships.save(new Dealership(dealerships.nextId(), "Sol Motores", "Málaga", "Calle Ibiza 3", "945762201", 40, DealershipType.MULTIBRAND, LocalDate.of(2019, 7, 4), true));

        cars.save(new Car(cars.nextId(), "Toyota", "Corolla", "1234KLM", 2023, 24500.0, FuelType.HYBRID, d1.id()));
        cars.save(new Car(cars.nextId(), "Tesla", "Model 3", "5678MNP", 2024, 39990.0, FuelType.ELECTRIC, d1.id()));
        cars.save(new Car(cars.nextId(), "SEAT", "Ibiza", "2345JKL", 2021, 16800.0, FuelType.GASOLINE, d2.id()));
        cars.save(new Car(cars.nextId(), "Volkswagen", "Golf", "3456LPQ", 2022, 26200.0, FuelType.DIESEL, d2.id()));
        cars.save(new Car(cars.nextId(), "Hyundai", "Tucson", "4567MRS", 2023, 31500.0, FuelType.HYBRID, d2.id()));
        cars.save(new Car(cars.nextId(), "Peugeot", "208", "6789HJK", 2019, 12900.0, FuelType.GASOLINE, d3.id()));
        cars.save(new Car(cars.nextId(), "Ford", "Focus", "7890GTR", 2018, 11500.0, FuelType.DIESEL, d3.id()));
        cars.save(new Car(cars.nextId(), "Renault", "Megane E-Tech", "8901NVB", 2025, 36400.0, FuelType.ELECTRIC, d4.id()));
    }
}
