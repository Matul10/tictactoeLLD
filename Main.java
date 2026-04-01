import Enums.WinStrategy;
import Game.TicTacToe;
import Model.Player;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Player matul = new Player(1,"matul", 'M');
        Player rahul = new Player(2,"rahul", 'R');

        TicTacToe game = new TicTacToe(2, List.of(matul,rahul), 2,WinStrategy.DEFAULT_WIN);
        game.startGame();
    }
}
