/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package module2;

/**
 * CONCEPT: AGGREGATION
 * This class stands alone. It only holds physical location data (Aisle and Row).
 * It is plugged into the Inventory class to form a "Has-A" relationship.
 */
public class ShelfLocation {
    private String aisle;
    private String row;

    public ShelfLocation() {}

    public ShelfLocation(String aisle, String row) {
        this.aisle = aisle;
        this.row = row;
    }

    public String getAisle() { return aisle; }
    public void setAisle(String aisle) { this.aisle = aisle; }

    public String getRow() { return row; }
    public void setRow(String row) { this.row = row; }
}

