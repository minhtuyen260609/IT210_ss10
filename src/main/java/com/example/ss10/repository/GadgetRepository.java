package com.example.ss10.repository;

import com.example.ss10.model.Gadget;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class GadgetRepository {
    private final Map<Long, Gadget> storage = new LinkedHashMap<>();
    private final AtomicLong idSequence = new AtomicLong();

    public List<Gadget> findAll() {
        return storage.values()
                .stream()
                .map(this::copyOf)
                .toList();
    }

    public Optional<Gadget> findById(Long id) {
        return Optional.ofNullable(storage.get(id))
                .map(this::copyOf);
    }

    public Gadget save(Gadget gadget) {
        Gadget gadgetToSave = copyOf(gadget);
        gadgetToSave.setId(idSequence.incrementAndGet());
        storage.put(gadgetToSave.getId(), copyOf(gadgetToSave));
        return copyOf(gadgetToSave);
    }

    public Gadget update(Gadget gadget) {
        if (gadget.getId() == null || !storage.containsKey(gadget.getId())) {
            throw new IllegalArgumentException("Không tìm thấy thiết bị cần cập nhật.");
        }

        storage.put(gadget.getId(), copyOf(gadget));
        return copyOf(gadget);
    }

    public void deleteById(Long id) {
        if (storage.remove(id) == null) {
            throw new IllegalArgumentException("Không tìm thấy thiết bị cần xóa.");
        }
    }

    private Gadget copyOf(Gadget source) {
        if (source == null) {
            return null;
        }

        return new Gadget(
                source.getId(),
                source.getProductName(),
                source.getBrand(),
                source.getStockQuantity(),
                source.getProductImage()
        );
    }
}
