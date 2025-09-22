package com.pradyut.snl.strategies;

import com.pradyut.snl.game.Game;

public class DefaultWinningStrategy implements WinningStrategy {
    
    @Override
    public boolean isWinner(Game game) {
        System.out.println("Checking default winning condition for game");
        return false;
    }
}