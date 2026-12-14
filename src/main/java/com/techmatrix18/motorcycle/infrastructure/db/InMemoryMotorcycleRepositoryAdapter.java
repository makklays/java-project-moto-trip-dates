package com.techmatrix18.motorcycle.infrastructure.db;

import com.techmatrix18.motorcycle.application.port.out.MotorcycleRepository;
import com.techmatrix18.motorcycle.domain.model.Motorcycle;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Временная заглушка - TODO: реализовать позже полностью работу с базой данных.
 *
 * @author Alexander Kuziv <makklays@gmail.com>
 * @company TechMatrix18
 * @version 0.0.1
 * @since 11.12.2026
 */

@Repository
public class InMemoryMotorcycleRepositoryAdapter implements MotorcycleRepository {

    private final ConcurrentHashMap<Long, Motorcycle> storage = new ConcurrentHashMap<>();

    @Override
    public Motorcycle save(Motorcycle motorcycle) {
        if (motorcycle.getId() != null) {
            storage.put(motorcycle.getId(), motorcycle);
        }
        return motorcycle;
    }

    @Override
    public Optional<Motorcycle> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Motorcycle> findByRiderId(Long riderId) {
        return storage.values().stream()
                .filter(m -> riderId.equals(m.getRiderId()))
                .toList();
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}

