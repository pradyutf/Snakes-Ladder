package com.pradyut.snl.strategies;

import com.pradyut.snl.entities.Player;
import com.pradyut.snl.game.Game;

public class DefaultInGameStrategy implements InGameStrategy {
    
    @Override
    public void apply(Game game, Player player) {
        System.out.println("Applying default in-game strategy for player " + player.getName());
    }
}