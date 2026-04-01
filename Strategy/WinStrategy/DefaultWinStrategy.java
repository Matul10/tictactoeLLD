package Strategy.WinStrategy;

import java.util.List;

public class DefaultWinStrategy implements Strategy{
    @Override
    public boolean isVictory(int i, int j, Character symbol, List<List<Character>> cells, int cellsForVictory) {
        //horizontal
        int prev = getCharOccurence(i,j-1,0,-1,symbol,cells);
        int next = getCharOccurence(i,j+1,0,1,symbol,cells);
//        System.out.println("h: " + prev + " " + next + " t: " + prev + next);
        if(prev + next + 1 == cellsForVictory) return true;

        // vertical
        prev = getCharOccurence(i-1,j,-1,0,symbol,cells);
        next = getCharOccurence(i+1,j,1,0,symbol,cells);
//        System.out.println("v: " + prev + " " + next + " t: " + prev + next + 1);
        if(prev + next + 1 == cellsForVictory) return true;

        // diagonal 1
        prev = getCharOccurence(i-1,j-1,-1,-1,symbol,cells);
        next = getCharOccurence(i+1,j+1,1,1,symbol,cells);
//        System.out.println("d: " + prev + " " + next + " t: " + prev + next + 1);
        if(prev + next + 1 == cellsForVictory) return true;

        // diagonal 2
        prev = getCharOccurence(i+1,j-1,1,-1,symbol,cells);
        next = getCharOccurence(i-1,j+1,-1,1,symbol,cells);
//        System.out.println("d: " + prev + " " + next + " t: " + (prev + next + 1));
        if(prev + next + 1 == cellsForVictory) return true;

        return false;
    }

    @Override
    public int getCharOccurence(int i, int j, int addI, int addJ, Character symbol,List<List<Character>> cells) {
        int row = cells.size();
        int col = cells.get(0).size();
        if(i<0 || i>=row || j<0 || j>=col || symbol != cells.get(i).get(j)) return 0;
        int count = 1 + getCharOccurence(i+addI, j+addJ, addI, addJ, symbol,cells);
        return count;
    }
}
