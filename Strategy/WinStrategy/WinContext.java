package Strategy.WinStrategy;

import java.util.List;

public class WinContext {
    private Strategy winStrategy;
    private int cellsForVictory;
    public WinContext(Strategy winStrategy, int cellsForVictory){
        this.winStrategy = winStrategy;
        this.cellsForVictory = cellsForVictory;
    }

    public void setWinStrategy(Strategy winStrategy) {
        this.winStrategy = winStrategy;
    }

    public void setCellsForVictory(int cellsForVictory){
        this.cellsForVictory = cellsForVictory;
    }

    public boolean checkWin(int i, int j, Character symbol, List<List<Character>> cells){
        return winStrategy.isVictory(i,j,symbol,cells,this.cellsForVictory);
    }
}
