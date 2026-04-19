package com.example.ss10.validator;

import com.example.ss10.web.form.GadgetForm;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class GadgetFormValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return GadgetForm.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        GadgetForm gadgetForm = (GadgetForm) target;

        validateProductName(gadgetForm.getProductName(), errors);
        validateBrand(gadgetForm.getBrand(), errors);
        validateStockQuantity(gadgetForm.getStockQuantity(), errors);
    }

    private void validateProductName(String productName, Errors errors) {
        if (productName == null || productName.isBlank()) {
            errors.rejectValue("productName", "gadget.productName.blank", "Tên thiết bị là bắt buộc.");
            return;
        }

        int length = productName.trim().length();
        if (length < 3 || length > 100) {
            errors.rejectValue("productName", "gadget.productName.length", "Tên thiết bị phải có từ 3 đến 100 ký tự.");
        }
    }

    private void validateBrand(String brand, Errors errors) {
        if (brand == null || brand.isBlank()) {
            errors.rejectValue("brand", "gadget.brand.blank", "Hãng sản xuất là bắt buộc.");
            return;
        }

        if (brand.chars().anyMatch(Character::isWhitespace)) {
            errors.rejectValue("brand", "gadget.brand.whitespace", "Hãng không được chứa khoảng trắng.");
        }
    }

    private void validateStockQuantity(String stockQuantity, Errors errors) {
        if (stockQuantity == null || stockQuantity.isBlank()) {
            errors.rejectValue("stockQuantity", "gadget.stockQuantity.blank", "Số lượng tồn kho là bắt buộc.");
            return;
        }

        try {
            int quantity = Integer.parseInt(stockQuantity.trim());
            if (quantity < 0) {
                errors.rejectValue("stockQuantity", "gadget.stockQuantity.negative", "Số lượng tồn kho phải lớn hơn hoặc bằng 0.");
            }
        } catch (NumberFormatException exception) {
            errors.rejectValue("stockQuantity", "gadget.stockQuantity.invalid", "Số lượng tồn kho phải là số nguyên.");
        }
    }
}
