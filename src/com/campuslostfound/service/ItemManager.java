package com.campuslostfound.service;

import com.campuslostfound.datastructures.linkedlist.ItemLinkedList;
import com.campuslostfound.datastructures.tree.CategoryTree;
import com.campuslostfound.model.Item;
import com.campuslostfound.model.ItemStatus;
import com.campuslostfound.model.ItemType;

import java.util.List;

public class ItemManager {
    private final ItemLinkedList itemList;
    private final CategoryTree categoryTree;

    public static final String[] CATEGORIES = {
        "Electronics", "Clothing", "Keys", "Books", "Accessories", "ID / Cards", "Other"
    };

    public ItemManager() {
        itemList = new ItemLinkedList();
        categoryTree = new CategoryTree();
        for (String cat : CATEGORIES) {
            categoryTree.addCategory(cat);
        }
    }

    public Item addItem(String name, String description, String category,
                        String location, String reportedBy, ItemType type) {
        Item item = new Item(name, description, category, location, reportedBy, type);
        itemList.add(item);
        categoryTree.addItem(item);
        return item;
    }

    public boolean removeItem(int id) {
        Item item = itemList.findById(id);
        if (item == null) return false;
        categoryTree.removeItem(item);
        return itemList.removeById(id);
    }

    public boolean updateStatus(int id, ItemStatus status) {
        return itemList.updateStatus(id, status);
    }

    public Item findById(int id)                      { return itemList.findById(id); }
    public List<Item> getAllItems()                    { return itemList.getAll(); }
    public List<Item> searchByCategory(String cat)    { return categoryTree.getItemsByCategory(cat); }
    public List<Item> searchByName(String keyword)    { return itemList.searchByName(keyword); }
    public List<String> getCategories()               { return categoryTree.getAllCategories(); }
    public int getTotalCount()                        { return itemList.getSize(); }
}
