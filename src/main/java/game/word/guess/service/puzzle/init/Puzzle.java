package game.word.guess.service.puzzle.init;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.repository.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.*;

import java.security.*;
import java.util.*;

@Service
@RequiredArgsConstructor
public class Puzzle {

    @Value("${game.path-post-fix}")
    private String pathPostFix;
    private final RetrieveFileStrings retrieveFileStrings;


    public int getWordsNum(int minChars, int maxChars) {
        return new SecureRandom().nextInt(minChars, maxChars + 1);
    }

    public String constructPath(String unCompletedPath, int wordsNum) {
        return unCompletedPath + "\\" + wordsNum + " " + pathPostFix;
    }

    public Puzzle_Answers getRegexToMatchingStringsNum(String path, GameLevel gameLevel) {
        List<String> stringsInFile = retrieveFileStrings.readStringsInFile(path);
        return new PuzzleSeeker().getRegexToMatchingStringsNum(stringsInFile, gameLevel);
    }
}
