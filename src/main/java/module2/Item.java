/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package module2;

/**
 * CONCEPT: INHERITANCE (Parent Class)
 * This is the superclass that holds basic variables used by any item.
 */
public class Item {
    // 'protected' allows the Child Class (Inventory) to access them directly
    protected int itemNo; 
    protected String name;

    public Item() {}

    public Item(int itemNo, String name) {
        this.itemNo = itemNo;
        this.name = name;
    }

    // Getters and Setters
    public int getItemNo() { return itemNo; }
    public void setItemNo(int itemNo) { this.itemNo = itemNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
