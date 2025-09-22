package com.pradyut.snl.entities;

public class Ladder implements GameEntity {
    private int startIndex;
    private int endIndex;
    
    public Ladder(int startIndex, int endIndex) {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }
    
    @Override
    public int getStartIndex() {
        return startIndex;
    }
    
    @Override
    public int getEndIndex() {
        return endIndex;
    }
}