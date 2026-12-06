package com.joyfe.concesionario.service;

import com.joyfe.concesionario.dto.CarSummaryResponse;
import com.joyfe.concesionario.dto.DealershipRequest;
import com.joyfe.concesionario.dto.DealershipResponse;
import com.joyfe.concesionario.dto.DealershipStatsResponse;
import com.joyfe.concesionario.dto.DealershipSummaryResponse;
import com.joyfe.concesionario.exception.DealershipAlreadyExistsException;
import com.joyfe.concesionario.exception.DealershipHasCarsException;
import com.joyfe.concesionario.exception.DealershipNotFoundException;
import com.joyfe.concesionario.mapper.DealershipMapper;
import com.joyfe.concesionario.model.Car;
import com.joyfe.concesionario.model.Dealership;
import com.joyfe.concesionario.model.DealershipType;
import com.joyfe.concesionario.model.FuelType;
import com.joyfe.concesionario.repository.CarRepository;
import com.joyfe.concesionario.repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DealershipService {

    private final DealershipRepository dealershipRepository;
    private final CarRepository carRepository;
    private final CarService carService;   // un servicio puede usar otro servicio
    private final DealershipMapper dealershipMapper;

    public DealershipService(DealershipRepository dealershipRepository, CarRepository carRepository,
                             CarService carService, DealershipMapper dealershipMapper) {
        this.dealershipRepository = dealershipRepository;
        this.carRepository = carRepository;
        this.carService = carService;
        this.dealershipMapper = dealershipMapper;
    }

    public List<DealershipSummaryResponse> findAll(DealershipType type) {
        return dealershipRepository.findAll().stream()
                .filter(dealership -> type == null || dealership.type() == type)
                .map(dealershipMapper::toSummary)
                .toList();
    }

    public DealershipResponse findById(Long id) {
        return dealershipMapper.toResponse(getDealership(id));
    }

    public List<CarSummaryResponse> carsOf(Long id) {
        return carService.findByDealershipId(id);
    }

    public DealershipStatsResponse getStats(Long id) {
        Dealership dealership = getDealership(id);
        List<Car> cars = carRepository.findAll().stream()
                .filter(car -> car.dealershipId().equals(id))
                .toList();

        Map<FuelType, Long> carsByFuelType = cars.stream()
                .collect(Collectors.groupingBy(Car::fuelType, Collectors.counting()));
        double averagePrice = cars.stream()
                .mapToDouble(Car::price)
                .average()
                .orElse(0.0);
        double averageYear = cars.stream()
                .mapToInt(Car::year)
                .average()
                .orElse(0.0);

        return new DealershipStatsResponse(
                dealership.id(),
                dealership.name(),
                cars.size(),
                carsByFuelType,
                averagePrice,
                averageYear
        );
    }

    public DealershipResponse create(DealershipRequest request) {
        dealershipExists(request.name(), null);

        Dealership saved = dealershipRepository.save(
                dealershipMapper.toEntity(dealershipRepository.nextId(), LocalDate.now(), request)
        );
        return dealershipMapper.toResponse(saved);
    }

    public DealershipResponse replace(Long id, DealershipRequest request){
        Dealership existing = getDealership(id);
        dealershipExists(request.name(), id);

        Dealership updated = dealershipMapper.toEntity(id, existing.openingDate(), request);
        return dealershipMapper.toResponse(dealershipRepository.save(updated));

    }

    public void delete(Long id) {
        getDealership(id);
        int cars = (int) carRepository.findAll().stream()
                .filter(car -> car.dealershipId().equals(id))
                .count();
        if (cars > 0) {
            throw new DealershipHasCarsException(id, cars);
        }
        dealershipRepository.deleteById(id);
    }

    private Dealership getDealership(Long id) {
        return dealershipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));
    }

    private void dealershipExists(String name, Long excludeId){
        String normalizedName = name.strip();
        boolean exists = dealershipRepository.findAll().stream()
                .filter(d -> !d.id().equals(excludeId))
                .anyMatch(dealership -> dealership.name().equalsIgnoreCase(normalizedName));
        if(exists){
            throw new DealershipAlreadyExistsException(normalizedName);
        }
    }
}
