package com.campuslostfound.datastructures.linkedlist;

import com.campuslostfound.model.Item;

public class ItemNode {
    public Item data;
    public ItemNode next;

    public ItemNode(Item data) {
        this.data = data;
        this.next = null;
    }
}
