package com.pradyut.snl.board;

import com.pradyut.snl.entities.*;
import java.util.List;
import java.util.ArrayList;

public class Board {
    private int size;
    private List<Cell> cells;
    
    public Board(int size) {
        this.size = size;
        this.cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            cells.add(new SimpleCell());
        }
    }
    
    public Cell getCell(int index) {
        if (index >= 0 && index < cells.size()) {
            return cells.get(index);
        }
        return new SimpleCell();
    }
    
    public void setCell(int index, Cell cell) {
        if (index >= 0 && index < cells.size()) {
            cells.set(index, cell);
        }
    }
    
    public void describe() {
        System.out.println("Board summary:");
        System.out.println("Size: " + size);
        System.out.println("Total cells: " + cells.size());
        long snakes = cells.stream().filter(cell -> cell instanceof Snake).count();
        long ladders = cells.stream().filter(cell -> cell instanceof Ladder).count();
        long simpleCells = cells.stream().filter(cell -> cell instanceof SimpleCell).count();
        System.out.println("Snakes: " + snakes + ", Ladders: " + ladders + ", Simple cells: " + simpleCells);
    }
    
    public int getSize() {
        return size;
    }
    
    public List<Cell> getCells() {
        return cells;
    }
}