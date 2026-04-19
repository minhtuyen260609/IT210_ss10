package com.example.ss10.service;

import com.example.ss10.model.Gadget;
import com.example.ss10.repository.GadgetRepository;
import com.example.ss10.web.form.GadgetForm;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GadgetService {
    private final GadgetRepository gadgetRepository;

    public GadgetService(GadgetRepository gadgetRepository) {
        this.gadgetRepository = gadgetRepository;
    }

    public List<Gadget> findAll() {
        return gadgetRepository.findAll();
    }

    public Gadget findById(Long id) {
        return gadgetRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy thiết bị với mã: " + id));
    }

    public Gadget create(GadgetForm gadgetForm) {
        return gadgetRepository.save(toGadget(gadgetForm));
    }

    public Gadget update(Long id, GadgetForm gadgetForm) {
        Gadget gadget = toGadget(gadgetForm);
        gadget.setId(id);
        return gadgetRepository.update(gadget);
    }

    public void deleteById(Long id) {
        gadgetRepository.deleteById(id);
    }

    private Gadget toGadget(GadgetForm gadgetForm) {
        Gadget gadget = new Gadget();
        gadget.setId(gadgetForm.getId());
        gadget.setProductName(gadgetForm.getProductName().trim());
        gadget.setBrand(gadgetForm.getBrand().trim());
        gadget.setStockQuantity(Integer.parseInt(gadgetForm.getStockQuantity().trim()));
        gadget.setProductImage(trimToNull(gadgetForm.getProductImage()));
        return gadget;
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }

        String trimmedValue = value.trim();
        return trimmedValue.isEmpty() ? null : trimmedValue;
    }
}
