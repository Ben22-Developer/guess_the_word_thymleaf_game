package game.word.guess.service.regex.hard;

import game.word.guess.service.regex.*;
import game.word.guess.service.regex.contract.*;
import lombok.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class HardRegex   implements GameLevelContract {

    private final Regex regex;

    @Value("${game.level.hard.range.min}")
    private int minChars;

    @Value("${game.level.hard.range.max}")
    private int maxChars;

    @Value("${game.level.hard.path}")
    private String hardPath;

    @Override
    public int getWordsNum() {
        return regex.getWordsNum(minChars, maxChars);
    }

    @Override
    public String constructPath() {
        return regex.constructPath(hardPath, getWordsNum());
    }

    @Override
    public HashMap<String, Integer> getRegexToMatchingStringsNum() {
        HashMap<String, Integer> map = new HashMap<>();

        while (map.isEmpty()) {
            map = regex.getRegexToMatchingStringsNum(constructPath());
        }
        return map;
    }
}