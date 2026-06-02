package com.campuslostfound.datastructures.tree;

import com.campuslostfound.model.Item;

import java.util.ArrayList;
import java.util.List;

/**
 * Binary Search Tree organized by category name (alphabetical).
 * Each node holds a list of items belonging to that category.
 */
public class CategoryTree {
    private CategoryTreeNode root;

    public CategoryTree() { root = null; }

    public void addCategory(String category) {
        root = insert(root, category);
    }

    private CategoryTreeNode insert(CategoryTreeNode node, String category) {
        if (node == null) return new CategoryTreeNode(category);
        int cmp = category.compareToIgnoreCase(node.category);
        if (cmp < 0)      node.left  = insert(node.left,  category);
        else if (cmp > 0) node.right = insert(node.right, category);
        return node;
    }

    private CategoryTreeNode findNode(CategoryTreeNode node, String category) {
        if (node == null) return null;
        int cmp = category.compareToIgnoreCase(node.category);
        if (cmp == 0) return node;
        return cmp < 0 ? findNode(node.left, category) : findNode(node.right, category);
    }

    public void addItem(Item item) {
        CategoryTreeNode node = findNode(root, item.getCategory());
        if (node == null) {
            addCategory(item.getCategory());
            node = findNode(root, item.getCategory());
        }
        node.addItem(item);
    }

    public void removeItem(Item item) {
        CategoryTreeNode node = findNode(root, item.getCategory());
        if (node != null) node.removeItem(item);
    }

    public List<Item> getItemsByCategory(String category) {
        CategoryTreeNode node = findNode(root, category);
        return node == null ? new ArrayList<>() : node.getItems();
    }

    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        inOrder(root, categories);
        return categories;
    }

    private void inOrder(CategoryTreeNode node, List<String> categories) {
        if (node == null) return;
        inOrder(node.left, categories);
        categories.add(node.category);
        inOrder(node.right, categories);
    }

    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        collectItems(root, items);
        return items;
    }

    private void collectItems(CategoryTreeNode node, List<Item> items) {
        if (node == null) return;
        collectItems(node.left, items);
        items.addAll(node.getItems());
        collectItems(node.right, items);
    }
}
