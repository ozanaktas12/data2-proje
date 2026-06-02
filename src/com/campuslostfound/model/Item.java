package com.campuslostfound.model;

import java.time.LocalDate;

public class Item {
    private static int idCounter = 1;

    private final int id;
    private String name;
    private String description;
    private String category;
    private String location;
    private String reportedBy;
    private final String reportDate;
    private ItemStatus status;
    private final ItemType type;

    public Item(String name, String description, String category,
                String location, String reportedBy, ItemType type) {
        this.id = idCounter++;
        this.name = name;
        this.description = description;
        this.category = category;
        this.location = location;
        this.reportedBy = reportedBy;
        this.reportDate = LocalDate.now().toString();
        this.type = type;
        this.status = (type == ItemType.LOST) ? ItemStatus.LOST : ItemStatus.FOUND;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }
    public String getReportDate() { return reportDate; }
    public ItemStatus getStatus() { return status; }
    public void setStatus(ItemStatus status) { this.status = status; }
    public ItemType getType() { return type; }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | %s | %s | %s",
            id, name, category, type, status, location);
    }
}
