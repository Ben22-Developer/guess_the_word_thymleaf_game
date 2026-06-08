package game.word.guess.service.regex.easy;

import org.springframework.beans.factory.annotation.Value;
import game.word.guess.service.regex.*;
import game.word.guess.service.regex.contract.*;
import lombok.*;
import org.springframework.stereotype.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class EasyRegex implements GameLevelContract {

    private final Regex regex;

    @Value("${game.level.easy.range.min}")
    private int minChars;

    @Value("${game.level.easy.range.max}")
    private int maxChars;

    @Value("${game.level.easy.path}")
    private String easyPath;

    @Override
    public int getWordsNum() {
        return regex.getWordsNum(minChars, maxChars);
    }

    @Override
    public String constructPath() {
        return regex.constructPath(easyPath, getWordsNum());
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
