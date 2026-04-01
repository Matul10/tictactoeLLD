package Factory.WinFactory;

import Enums.WinStrategy;
import Strategy.WinStrategy.DefaultWinStrategy;
import Strategy.WinStrategy.Strategy;

public class WinFactory {
    public static Strategy get(WinStrategy winStrategy){
        return switch (winStrategy){
            case DEFAULT_WIN -> new DefaultWinStrategy();
            default -> throw new IllegalArgumentException("invalid win strategy");
        };
    }
}
