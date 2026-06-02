package com.campuslostfound.model;

public enum ItemType {
    LOST("Lost"),
    FOUND("Found");

    private final String displayName;

    ItemType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() { return displayName; }
}
