package com.pradyut.snl.game;

import com.pradyut.snl.board.*;
import com.pradyut.snl.entities.*;
import com.pradyut.snl.services.DiceService;
import com.pradyut.snl.strategies.*;
import java.util.List;
import java.util.ArrayList;

public class Game {
    private Board board;
    private List<Player> players;
    private StartStrategy startStrategy;
    private InGameStrategy inGameStrategy;
    private WinningStrategy winningStrategy;
    private int currentPlayerIndex;
    
    private Game(Board board, List<Player> players, StartStrategy startStrategy, 
                InGameStrategy inGameStrategy, WinningStrategy winningStrategy) {
        this.board = board;
        this.players = players;
        this.startStrategy = startStrategy != null ? startStrategy : new DefaultStartStrategy();
        this.inGameStrategy = inGameStrategy != null ? inGameStrategy : new DefaultInGameStrategy();
        this.winningStrategy = winningStrategy != null ? winningStrategy : new DefaultWinningStrategy();
        this.currentPlayerIndex = 0;
    }
    
    public void playTurn() {
        if (players.isEmpty()) {
            System.out.println("No players in the game!");
            return;
        }
        
        Player currentPlayer = players.get(currentPlayerIndex);
        System.out.println("\n--- " + currentPlayer.getName() + "'s turn ---");
        
        int diceRoll = DiceService.roll();
        
        int newPosition = currentPlayer.getCurrentPosition() + diceRoll;
        System.out.println("Moving to position: " + newPosition);
        
        if (newPosition < board.getSize()) {
            currentPlayer.moveTo(newPosition);
            Cell cell = board.getCell(newPosition);
            cell.moveTo(currentPlayer);
        } else {
            System.out.println("Move would go beyond board, staying at current position");
        }
        
        inGameStrategy.apply(this);
        
        boolean isWinner = winningStrategy.isWinner(this);
        if (isWinner) {
            System.out.println("Game has a winner!");
        }
        
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }
    
    public Board getBoard() { return board; }
    public List<Player> getPlayers() { return players; }
    public Player getCurrentPlayer() { 
        if (players.isEmpty()) return null;
        return players.get(currentPlayerIndex); 
    }
    public StartStrategy getStartStrategy() { return startStrategy; }
    public InGameStrategy getInGameStrategy() { return inGameStrategy; }
    public WinningStrategy getWinningStrategy() { return winningStrategy; }
    
    public static class GameBuilder {
        private Board board;
        private List<Player> players = new ArrayList<>();
        private StartStrategy startStrategy;
        private InGameStrategy inGameStrategy;
        private WinningStrategy winningStrategy;
        
        public GameBuilder board(Board board) {
            this.board = board;
            return this;
        }
        
        public GameBuilder players(List<Player> players) {
            this.players = players;
            return this;
        }
        
        public GameBuilder startStrategy(StartStrategy startStrategy) {
            this.startStrategy = startStrategy;
            return this;
        }
        
        public GameBuilder inGameStrategy(InGameStrategy inGameStrategy) {
            this.inGameStrategy = inGameStrategy;
            return this;
        }
        
        public GameBuilder winningStrategy(WinningStrategy winningStrategy) {
            this.winningStrategy = winningStrategy;
            return this;
        }
        
        public Game build() {
            if (board == null) {
                throw new IllegalStateException("Board is required");
            }
            if (players.isEmpty()) {
                throw new IllegalStateException("At least one player is required");
            }
            
            Game game = new Game(board, players, startStrategy, inGameStrategy, winningStrategy);
            
            game.getStartStrategy().apply(game);
            
            return game;
        }
    }
}