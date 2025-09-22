package com.pradyut.snl.strategies;

import com.pradyut.snl.game.Game;

public class SkipTurnStrategy implements InGameStrategy {
    
    @Override
    public void apply(Game game) {
        System.out.println("Skip turn strategy applied - next player might lose their turn");
    }
}