package com.pradyut.snl.board;

import com.pradyut.snl.entities.*;
import java.util.List;

public class BoardFactory {
    
    public static Board createBoard(int size, List<Snake> snakes, List<Ladder> ladders) {
        System.out.println("Placing snakes and ladders on board");
        
        Board board = new Board(size);
        
        for (Snake snake : snakes) {
            int startIndex = snake.getStartIndex();
            if (startIndex < size) {
                board.setCell(startIndex, snake);
                System.out.println("Placed snake from " + snake.getStartIndex() + " to " + snake.getEndIndex());
            }
        }
        
        for (Ladder ladder : ladders) {
            int startIndex = ladder.getStartIndex();
            if (startIndex < size) {
                board.setCell(startIndex, ladder);
                System.out.println("Placed ladder from " + ladder.getStartIndex() + " to " + ladder.getEndIndex());
            }
        }
        
        return board;
    }
}