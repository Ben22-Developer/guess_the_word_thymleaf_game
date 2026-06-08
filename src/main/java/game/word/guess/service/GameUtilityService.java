package game.word.guess.service;

import game.word.guess.enum_.*;
import game.word.guess.service.regex.*;
import game.word.guess.service.regex.contract.*;
import jakarta.annotation.*;
import lombok.*;
import org.springframework.stereotype.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class GameUtilityService {

    private final Regex regex;

    @Resource(name = "easyRegex")
    private GameLevelContract easy;

    @Resource(name = "mediumRegex")
    private GameLevelContract medium;

    @Resource(name = "hardRegex")
    private GameLevelContract hard;

    public HashMap<String, Integer> getRegexToMatchingStringsNum (GameLevel gameLevel)
    {
        return switch (gameLevel) {
            case EASY -> easy.getRegexToMatchingStringsNum();
            case MEDIUM -> medium.getRegexToMatchingStringsNum();
            case HARD -> hard.getRegexToMatchingStringsNum();
        };
    }
}
