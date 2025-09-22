package com.pradyut.snl.entities;

public interface GameEntity extends Cell {
    int startIndex = 0;
    int endIndex = 0;
    
    int getStartIndex();
    
    int getEndIndex();
    
    @Override
    default Cell moveTo(Player player) {
        System.out.println("This is a " + this.getClass().getSimpleName() + 
                          " from " + getStartIndex() + " to " + getEndIndex() + 
                          "; would move player accordingly");
        return this;
    }
}