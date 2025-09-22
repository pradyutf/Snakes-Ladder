package com.pradyut.snl.strategies;

import com.pradyut.snl.game.Game;

public class DefaultInGameStrategy implements InGameStrategy {
    
    @Override
    public void apply(Game game) {
        System.out.println("Applying default in-game strategy for current turn");
    }
}