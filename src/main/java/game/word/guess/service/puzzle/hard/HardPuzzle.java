package game.word.guess.service.puzzle.hard;

import game.word.guess.dto.*;
import game.word.guess.service.puzzle.*;
import game.word.guess.service.puzzle.contract.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class HardPuzzle implements GameLevelContract {

    private final Puzzle puzzle;

    @Value("${game.level.hard.range.min}")
    private int minChars;

    @Value("${game.level.hard.range.max}")
    private int maxChars;

    @Value("${game.level.hard.path}")
    private String hardPath;

    @Override
    public int getWordsNum() {
        return puzzle.getWordsNum(minChars, maxChars);
    }

    @Override
    public String constructPath() {
        return puzzle.constructPath(hardPath, getWordsNum());
    }

    @Override
    public Puzzle_Answers getPuzzleToCorrespondingAnswers() {
        Puzzle_Answers puzzle_answers = new Puzzle_Answers();

        while (puzzle_answers.getPuzzle() == null) {
            puzzle_answers = puzzle.getRegexToMatchingStringsNum(constructPath());
        }
        return puzzle_answers;
    }
}