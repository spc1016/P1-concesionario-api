package com.joyfe.concesionario.repository;

import com.joyfe.concesionario.model.Dealership;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Un único objeto (singleton) al que llegan peticiones de muchos hilos a la vez:
// ConcurrentHashMap y AtomicInteger son seguros con varios hilos; LinkedHashMap y "count() + 1" no.
@Repository
public class InMemoryDealershipRepository implements DealershipRepository {

    private final Map<Long, Dealership> dealerships = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Dealership save(Dealership dealership) {
        dealerships.put(dealership.id(), dealership);
        return dealership;
    }

    @Override
    public Optional<Dealership> findById(Long id) {
        return Optional.ofNullable(dealerships.get(id));
    }

    // ConcurrentHashMap no guarda el orden de inserción: ordenamos para dar siempre el mismo orden
    @Override
    public List<Dealership> findAll() {
        return dealerships.values().stream()
                .sorted(Comparator.comparing(Dealership::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return dealerships.remove(id) != null;
    }

    @Override
    public int count() {
        return dealerships.size();
    }
}
