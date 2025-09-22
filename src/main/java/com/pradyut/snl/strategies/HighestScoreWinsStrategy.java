package com.pradyut.snl.strategies;

import com.pradyut.snl.entities.Player;
import com.pradyut.snl.game.Game;

public class HighestScoreWinsStrategy implements WinningStrategy {
    
    @Override
    public boolean isWinner(Game game, Player player) {
        System.out.println("Checking highest score winning condition for " + player.getName());
        System.out.println("Player " + player.getName() + " is at position " + player.getCurrentPosition());
        return false;
    }
}