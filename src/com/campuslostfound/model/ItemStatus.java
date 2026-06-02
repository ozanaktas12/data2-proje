package com.campuslostfound.model;

public enum ItemStatus {
    LOST("Lost"),
    FOUND("Found"),
    RETURNED("Returned to Owner");

    private final String displayName;

    ItemStatus(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() { return displayName; }
}
