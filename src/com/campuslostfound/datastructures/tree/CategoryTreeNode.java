package com.campuslostfound.datastructures.tree;

import com.campuslostfound.model.Item;

import java.util.ArrayList;
import java.util.List;

public class CategoryTreeNode {
    public String category;
    public List<Item> items;
    public CategoryTreeNode left;
    public CategoryTreeNode right;

    public CategoryTreeNode(String category) {
        this.category = category;
        this.items = new ArrayList<>();
        this.left = null;
        this.right = null;
    }

    public void addItem(Item item) { items.add(item); }
    public boolean removeItem(Item item) { return items.remove(item); }
    public List<Item> getItems() { return new ArrayList<>(items); }
}
