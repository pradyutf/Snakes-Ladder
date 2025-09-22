package com.pradyut.snl;

import com.pradyut.snl.board.*;
import com.pradyut.snl.entities.*;
import com.pradyut.snl.game.Game;
import com.pradyut.snl.strategies.*;
import java.util.Arrays;
import java.util.List;

public class App {
    
    public static void main(String[] args) {
        System.out.println("=== Starting Snakes and Ladders Game ===\n");
        
        List<Snake> snakes = Arrays.asList(
            new Snake(16, 6),
            new Snake(47, 26),
            new Snake(49, 11),
            new Snake(56, 53),
            new Snake(62, 19),
            new Snake(64, 60),
            new Snake(87, 24),
            new Snake(93, 73),
            new Snake(95, 75),
            new Snake(98, 78)
        );
        
        List<Ladder> ladders = Arrays.asList(
            new Ladder(1, 38),
            new Ladder(4, 14),
            new Ladder(9, 31),
            new Ladder(21, 42),
            new Ladder(28, 84),
            new Ladder(36, 44),
            new Ladder(51, 67),
            new Ladder(71, 91),
            new Ladder(80, 100)
        );
        
        System.out.println("Creating game board...");
        Board board = BoardFactory.createBoard(100, snakes, ladders);
        board.describe();
        
        // Create players
        System.out.println("\nCreating players...");
        List<Player> players = Arrays.asList(
            new Player("Alice"),
            new Player("Bob"),
            new Player("Charlie")
        );
        
        for (Player player : players) {
            System.out.println("Player created: " + player.getName() + " starting at position " + player.getCurrentPosition());
        }
        
        // Build game using GameBuilder
        System.out.println("\nBuilding game...");
        Game game = new Game.GameBuilder()
            .board(board)
            .players(players)
            .startStrategy(new DefaultStartStrategy())
            .inGameStrategy(new DefaultInGameStrategy())
            .winningStrategy(new DefaultWinningStrategy())
            .build();
        
        System.out.println("Game built successfully!");
        
        // Play a few turns to demonstrate
        System.out.println("\n=== Playing Game Turns ===");
        for (int turn = 1; turn <= 6; turn++) {
            System.out.println("\n--- Turn " + turn + " ---");
            game.playTurn();
        }
        
        System.out.println("\n=== Game Demo Complete ===");
        System.out.println("This is a stub implementation with all logic replaced by print statements.");
    }
}