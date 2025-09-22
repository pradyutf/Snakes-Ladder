package com.pradyut.snl.strategies;

import com.pradyut.snl.game.Game;

public class DefaultStartStrategy implements StartStrategy {
    
    @Override
    public void apply(Game game) {
        System.out.println("Applying default start strategy - game begins normally");
    }
}