package com.pradyut.snl.strategies;

import com.pradyut.snl.game.Game;

public class FastStartStrategy implements StartStrategy {
    
    @Override
    public void apply(Game game) {
        System.out.println("Applying fast start strategy - players get bonus moves at game start");
    }
}