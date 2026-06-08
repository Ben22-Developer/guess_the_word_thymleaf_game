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
    private String minChars;

    @Value("${game.level.easy.range.max}")
    private String maxChars;

    @Override
    public int getWordsNum() {
        return regex.getWordsNum();
    }

    @Override
    public String constructPath() {
        return "";
    }

    @Override
    public HashMap<String, Integer> getRegexToMatchingStringsNum() {
        return null;
    }
}
