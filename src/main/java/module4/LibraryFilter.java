/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package module4;

/**
 *
 * @author adzim
 */
public class LibraryFilter {
    protected String filterKeyword;

    // Simple constructor to initialize common fields
    public LibraryFilter(String filterKeyword) {
        this.filterKeyword = filterKeyword;
    }

    public String getFilterKeyword() {
        return filterKeyword;
    }

    public void setFilterKeyword(String filterKeyword) {
        this.filterKeyword = filterKeyword;
    }
}
