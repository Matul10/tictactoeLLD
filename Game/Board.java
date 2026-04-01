package Game;

import Enums.WinStrategy;
import Factory.WinFactory.WinFactory;
import Strategy.WinStrategy.Strategy;
import Strategy.WinStrategy.WinContext;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Board {
    private List<List<Character>> cells;
    private int emptyCells;
    private int cellCountForVictory;
    private WinContext winChecker;

    public Board(int rowSize, int cellsForVictory, WinStrategy winStrategy){
        this.cells = new ArrayList<>(rowSize);
        for(int i = 0; i<rowSize;i++){
            cells.add(new ArrayList<>(Collections.nCopies(rowSize,'-')));
        }
        this.emptyCells = rowSize*rowSize;
        this.cellCountForVictory = cellsForVictory;
        this.winChecker = new WinContext(WinFactory.get(winStrategy),cellsForVictory);
    }

    public List<Integer> getIndex(int num){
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

    public boolean areIndexesValid(int i, int j){
        int rowSize = cells.size();
        if(i>=rowSize || i == -1 || cells.get(i).get(j) != '-') return false;
        return true;
    }

    public boolean didPlayerWin(int i, int j, Character symbol){
        return winChecker.checkWin(i,j,symbol,cells);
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

    public void updateCell(int i, int j, Character symbol) {
        cells.get(i).set(j,symbol);
    }

    public void updateEmptyCells(int emptyCells){
        this.emptyCells = emptyCells;
    }
    public int getEmptyCells(){
        return this.emptyCells;
    }

    public int getTotalCells(){
        int rowSize = cells.size();
        return rowSize*rowSize;
    }
}
