package com.pradyut.snl.strategies;

import com.pradyut.snl.entities.Player;
import com.pradyut.snl.game.Game;

public class HighestScoreWinsStrategy implements WinningStrategy {
    
    @Override
    public boolean isWinner(Game game) {
        System.out.println("Checking highest score winning condition across all players");
        
        Player highestPlayer = null;
        int highestPosition = -1;
        
        for (Player player : game.getPlayers()) {
            System.out.println("Player " + player.getName() + " is at position " + player.getCurrentPosition());
            if (player.getCurrentPosition() > highestPosition) {
                highestPosition = player.getCurrentPosition();
                highestPlayer = player;
            }
        }
        
        if (highestPlayer != null) {
            System.out.println("Current leader: " + highestPlayer.getName() + " at position " + highestPosition);
        }
        
        return false;
    }
}