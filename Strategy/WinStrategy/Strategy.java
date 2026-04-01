package Strategy.WinStrategy;

import java.util.List;

public interface Strategy {
    boolean isVictory(int i, int j, Character symbol, List<List<Character>> cells, int cellsForVictory);
    int getCharOccurence(int i, int j, int addI, int addJ, Character symbol,List<List<Character>> cells);
}
