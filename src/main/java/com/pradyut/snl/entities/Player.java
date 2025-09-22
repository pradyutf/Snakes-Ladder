package com.pradyut.snl.entities;

public class Player {
    private String name;
    private int currentPosition;
    
    public Player(String name) {
        this.name = name;
        this.currentPosition = 0;
    }
    
    public Player(String name, int currentPosition) {
        this.name = name;
        this.currentPosition = currentPosition;
    }
    
    public void moveTo(int newPos) {
        System.out.println("Player " + name + " moves from position " + currentPosition + " to position " + newPos);
        this.currentPosition = newPos;
    }
    
    public String getName() {
        return name;
    }
    
    public int getCurrentPosition() {
        return currentPosition;
    }
    
    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }
}