package com.session07.model;

public class Dish {
    private Long id;
    private String name;
    private String category; // Để map với Dropdown "Nhóm món ăn"
    private Double price;
    private String description;
    private boolean available;

    public Dish() {
    }
    public Dish(String name, String category) {
        this.name = name;
        this.category = category;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
