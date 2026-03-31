package Game;

import Model.Player;

import java.util.*;

public class TicTacToe {
    private List<Player> players;
    private List<List<Character>> cells;
    private boolean gameCompleted;
    private int currentPlayerIndex;
    private int emptyCells;
    private int cellCountForVictory;

    public TicTacToe(int rowSize, List<Player> players){
        //invalid inputs
        if(players == null || players.size() < 2){
            throw new IllegalArgumentException("invalid number of players");
        }
        if(rowSize<3){
            throw new IllegalArgumentException("invalid row size");
        }
        //initialise
        this.players = players;
        this.cells = new ArrayList<>(rowSize);
        for(int i = 0; i<rowSize;i++){
            cells.add(new ArrayList<>(Collections.nCopies(rowSize,'-')));
        }
        this.emptyCells = rowSize*rowSize;
        this.gameCompleted = false;
        this.currentPlayerIndex = 0;
        this.cellCountForVictory = rowSize;
    }

    //methods
    private boolean runGame(){
        Scanner sc = new Scanner(System.in);
        while(!gameCompleted){
            //print board
            printBoard();
            // get player details
            Player player = players.get(currentPlayerIndex);
            Character symbol = player.getSymbol();

            // get cell input
            System.out.println(player.getName() + "'s turn, please enter your box number!");
            int num = sc.nextInt();
            List<Integer> indexes = getIndex(num);
            int i = indexes.get(0);
            int j = indexes.get(1);

            //check if indexes are valid
            boolean isValid = areIndexesValid(i,j);
            if(!isValid){
                System.out.println("Invalid cell number entered");
                continue;
            }

            // update symbol
            cells.get(i).set(j,symbol);
            emptyCells--;

            // did player win
            boolean isWin = didPlayerWin(i,j,symbol);
            if(isWin) return true;

            if(emptyCells == 0) break;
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
        printBoard();
    }
    private List<Integer> getIndex(int num){
        List<Integer> ans = new ArrayList<>(2);
        int rowSize = cells.size();
        if(num<0){
            ans.add(-1);
            ans.add(-1);
            return ans;
        }
        ans.add(num/rowSize);
        ans.add(num%rowSize);
        return ans;
    }
    private boolean areIndexesValid(int i, int j){
        int rowSize = cells.size();
        if(i>=rowSize || i == -1 || cells.get(i).get(j) != '-') return false;
        return true;
    }

    private boolean didPlayerWin(int i, int j, Character symbol){
        //horizontal
        int prev = getCharOccurence(i,j-1,0,-1,symbol);
        int next = getCharOccurence(i,j+1,0,1,symbol);
//        System.out.println("h: " + prev + " " + next + " t: " + prev + next);
        if(prev + next + 1 == cellCountForVictory) return true;

        // vertical
        prev = getCharOccurence(i-1,j,-1,0,symbol);
        next = getCharOccurence(i+1,j,1,0,symbol);
//        System.out.println("v: " + prev + " " + next + " t: " + prev + next + 1);
        if(prev + next + 1 == cellCountForVictory) return true;

        // diagonal 1
        prev = getCharOccurence(i-1,j-1,-1,-1,symbol);
        next = getCharOccurence(i+1,j+1,1,1,symbol);
//        System.out.println("d: " + prev + " " + next + " t: " + prev + next + 1);
        if(prev + next + 1 == cellCountForVictory) return true;

        // diagonal 2
        prev = getCharOccurence(i+1,j-1,1,-1,symbol);
        next = getCharOccurence(i-1,j+1,-1,1,symbol);
//        System.out.println("d: " + prev + " " + next + " t: " + (prev + next + 1));
        if(prev + next + 1 == cellCountForVictory) return true;

        return false;
    }

    private int getCharOccurence(int i, int j, int addI, int addJ, Character symbol){
        int row = cells.size();
        int col = cells.get(0).size();
        if(i<0 || i>=row || j<0 || j>=col || symbol != cells.get(i).get(j)) return 0;
        int count = 1 + getCharOccurence(i+addI, j+addJ, addI, addJ, symbol);
        return count;
    }

    public void printBoard(){
        for(int i=0;i<cells.size();i++){
            List<Character> chars = cells.get(i);
            for(int j=0;j<chars.size();j++){
                if(chars.get(j) == '-') System.out.print(i*cells.size() + j);
                else System.out.print(chars.get(j));

                if(j != chars.size() -1) System.out.print(" | ");
            }
            System.out.println("");
        }
    }


}
