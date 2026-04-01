package Game;

import Enums.WinStrategy;
import Model.Player;
import Strategy.WinStrategy.Strategy;

import java.util.*;

public class TicTacToe {
    private List<Player> players;
    private boolean gameCompleted;
    private int currentPlayerIndex;
    private Board gameBoard;

//    public TicTacToe(int rowSize, List<Player> players, WinStrategy winStrategy){
//        this(rowSize,players,rowSize,winStrategy);
//    }
    public TicTacToe(int rowSize, List<Player> players, int cellsForVictory, WinStrategy winStrategy){
        //invalid inputs
        if(players == null || players.size() < 2){
            throw new IllegalArgumentException("invalid number of players");
        }
        if(rowSize<2){
            throw new IllegalArgumentException("invalid row size");
        }
        if(cellsForVictory >rowSize || cellsForVictory<1){
            throw new IllegalArgumentException("cells for victory cant be lesser than 1 or greater than row size");
        }
        //initialise
        gameBoard = new Board(rowSize,cellsForVictory,winStrategy);
        this.players = players;
        this.gameCompleted = false;
        this.currentPlayerIndex = 0;
    }

    //methods
    private boolean runGame(){
        Scanner sc = new Scanner(System.in);
        while(!gameCompleted){
            //print board
            gameBoard.printBoard();
            // get player details
            Player player = players.get(currentPlayerIndex);
            Character symbol = player.getSymbol();

            // get cell input
            System.out.println(player.getName() + "'s turn, please enter your box number!");
            if (!sc.hasNextInt()) {
                // consume the invalid token and prompt again
                System.out.println("Invalid entry. Please enter a number.");
                sc.next(); // consume bad token
                continue;
            }
            int num = sc.nextInt();
            if(num<0 || num >= gameBoard.getTotalCells()){
                System.out.println("invalid cell number");
                continue;
            }
            List<Integer> indexes = gameBoard.getIndex(num);
            int i = indexes.get(0);
            int j = indexes.get(1);

            //check if indexes are valid
            boolean isValid = gameBoard.areIndexesValid(i,j);
            if(!isValid){
                System.out.println("Invalid cell number entered");
                continue;
            }

            // update symbol
            gameBoard.updateCell(i,j,symbol);
            gameBoard.updateEmptyCells(gameBoard.getEmptyCells()-1);

            // did player win
            boolean isWin = gameBoard.didPlayerWin(i,j,symbol);
            if(isWin) return true;

            if(gameBoard.getEmptyCells() == 0) break;
            currentPlayerIndex = (currentPlayerIndex == players.size()-1) ? 0 : currentPlayerIndex+1;
        }
        return false;
    }
    public void startGame(){
        boolean someBodyWon = runGame();
        if (someBodyWon){
            Player player = players.get(currentPlayerIndex);
            System.out.println(player.getName() + " won !!!");
        }else{
            System.out.println("Game completed, it's a draw !!!");
        }
        gameBoard.printBoard();
    }



}
