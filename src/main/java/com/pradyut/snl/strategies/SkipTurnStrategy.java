package com.pradyut.snl.strategies;

import com.pradyut.snl.entities.Player;
import com.pradyut.snl.game.Game;

public class SkipTurnStrategy implements InGameStrategy {
    
    @Override
    public void apply(Game game, Player player) {
        System.out.println("Skip turn strategy applied - " + player.getName() + " might lose next turn");
    }
}