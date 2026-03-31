import Game.TicTacToe;
import Model.Player;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Player matul = new Player(1,"matul", 'M');
        Player rahul = new Player(2,"rahul", 'R');

        TicTacToe game = new TicTacToe(3, List.of(matul,rahul));
        game.startGame();
    }
}
