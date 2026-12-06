package com.joyfe.concesionario;

import com.joyfe.concesionario.repository.CarRepository;
import com.joyfe.concesionario.repository.DealershipRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Carga los datos de ejemplo al arrancar, mientras no tengamos base de datos (09.06).
@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final CarRepository cars;
    private final DealershipRepository dealership;

    public DataLoader(CarRepository cars, DealershipRepository dealership) {
        this.cars = cars;
        this.dealership = dealership;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(cars, dealership);
        log.info("Datos de ejemplo cargados: {} coches y {} concesionarios", cars.count(), dealership.count());
    }
}
