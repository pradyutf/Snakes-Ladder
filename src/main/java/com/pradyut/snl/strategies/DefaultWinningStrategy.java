package com.pradyut.snl.strategies;

import com.pradyut.snl.entities.Player;
import com.pradyut.snl.game.Game;

public class DefaultWinningStrategy implements WinningStrategy {
    
    @Override
    public boolean isWinner(Game game, Player player) {
        System.out.println("Checking default winning condition for " + player.getName());
        return false;
    }
}