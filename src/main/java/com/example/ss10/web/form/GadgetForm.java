package com.example.ss10.web.form;

import com.example.ss10.model.Gadget;

public class GadgetForm {
    private Long id;
    private String productName;
    private String brand;
    private String stockQuantity;
    private String productImage;

    public GadgetForm() {
    }

    public GadgetForm(Long id, String productName, String brand, String stockQuantity, String productImage) {
        this.id = id;
        this.productName = productName;
        this.brand = brand;
        this.stockQuantity = stockQuantity;
        this.productImage = productImage;
    }

    public static GadgetForm fromGadget(Gadget gadget) {
        return new GadgetForm(
                gadget.getId(),
                gadget.getProductName(),
                gadget.getBrand(),
                gadget.getStockQuantity() == null ? null : String.valueOf(gadget.getStockQuantity()),
                gadget.getProductImage()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(String stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getProductImage() {
        return productImage;
    }

    public void setProductImage(String productImage) {
        this.productImage = productImage;
    }
}
