package com.pradyut.snl.strategies;

import com.pradyut.snl.game.Game;

public interface WinningStrategy {
    boolean isWinner(Game game);
}