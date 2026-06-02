package com.campuslostfound.datastructures.linkedlist;

import com.campuslostfound.model.Item;
import com.campuslostfound.model.ItemStatus;

import java.util.ArrayList;
import java.util.List;

public class ItemLinkedList {
    private ItemNode head;
    private int size;

    public ItemLinkedList() {
        head = null;
        size = 0;
    }

    public void add(Item item) {
        ItemNode newNode = new ItemNode(item);
        if (head == null) {
            head = newNode;
        } else {
            ItemNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public boolean removeById(int id) {
        if (head == null) return false;
        if (head.data.getId() == id) {
            head = head.next;
            size--;
            return true;
        }
        ItemNode current = head;
        while (current.next != null) {
            if (current.next.data.getId() == id) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public Item findById(int id) {
        ItemNode current = head;
        while (current != null) {
            if (current.data.getId() == id) return current.data;
            current = current.next;
        }
        return null;
    }

    public List<Item> searchByName(String keyword) {
        List<Item> result = new ArrayList<>();
        String lower = keyword.toLowerCase();
        ItemNode current = head;
        while (current != null) {
            if (current.data.getName().toLowerCase().contains(lower) ||
                current.data.getDescription().toLowerCase().contains(lower)) {
                result.add(current.data);
            }
            current = current.next;
        }
        return result;
    }

    public boolean updateStatus(int id, ItemStatus newStatus) {
        Item item = findById(id);
        if (item != null) {
            item.setStatus(newStatus);
            return true;
        }
        return false;
    }

    public List<Item> getAll() {
        List<Item> items = new ArrayList<>();
        ItemNode current = head;
        while (current != null) {
            items.add(current.data);
            current = current.next;
        }
        return items;
    }

    public int getSize() { return size; }
    public boolean isEmpty() { return head == null; }
}
