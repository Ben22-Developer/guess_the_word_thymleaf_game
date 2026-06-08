package game.word.guess.service.regex.medium;

import game.word.guess.service.regex.*;
import game.word.guess.service.regex.contract.*;
import lombok.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class MediumRegex  implements GameLevelContract {

    private final Regex regex;

    @Value("${game.level.medium.range.min}")
    private int minChars;

    @Value("${game.level.medium.range.max}")
    private int maxChars;

    @Value("${game.level.medium.path}")
    private String mediumPath;

    @Override
    public int getWordsNum() {
        return regex.getWordsNum(minChars, maxChars);
    }

    @Override
    public String constructPath() {
        return regex.constructPath(mediumPath, getWordsNum());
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
