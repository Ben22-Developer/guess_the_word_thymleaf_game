package game.word.guess.service.puzzle.level.contract.medium;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.service.puzzle.init.*;
import game.word.guess.service.puzzle.level.contract.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.*;

@Service
@RequiredArgsConstructor
public class MediumPuzzle implements GameLevelContract {

    private final Puzzle puzzle;

    @Value("${game.level.medium.range.min}")
    private int minChars;

    @Value("${game.level.medium.range.max}")
    private int maxChars;

    @Value("${game.level.medium.path}")
    private String mediumPath;

    @Override
    public int getWordsNum() {
        return puzzle.getWordsNum(minChars, maxChars);
    }

    @Override
    public String constructPath() {
        return puzzle.constructPath(mediumPath, getWordsNum());
    }

    @Override
    public String constructPath(int wordsNum) {
        return puzzle.constructPath(mediumPath, wordsNum);
    }

    @Override
    public Puzzle_Answers getPuzzleToCorrespondingAnswers() {
        Puzzle_Answers puzzle_answers = new Puzzle_Answers();

        while (puzzle_answers.getPuzzle() == null) {
            puzzle_answers = puzzle.getRegexToMatchingStringsNum(constructPath(), GameLevel.MEDIUM);
        }
        return puzzle_answers;
    }
}
