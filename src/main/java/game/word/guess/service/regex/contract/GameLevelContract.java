package game.word.guess.service.regex.contract;

import java.util.*;

public interface GameLevelContract {
    int getWordsNum();
    String constructPath();
    public HashMap<String, Integer> getRegexToMatchingStringsNum();
}
