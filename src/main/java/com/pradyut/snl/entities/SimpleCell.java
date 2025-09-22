package com.pradyut.snl.entities;

public class SimpleCell implements Cell {
    
    @Override
    public Cell moveTo(Player player) {
        System.out.println("Player stays here");
        return this;
    }
}