package com.pradyut.snl.strategies;

import com.pradyut.snl.entities.Player;
import com.pradyut.snl.game.Game;

public interface WinningStrategy {
    boolean isWinner(Game game, Player player);
}