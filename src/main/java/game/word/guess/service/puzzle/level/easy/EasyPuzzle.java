package game.word.guess.service.puzzle.level.easy;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.service.puzzle.init.*;
import game.word.guess.service.puzzle.level.contract.*;
import org.springframework.beans.factory.annotation.Value;
import lombok.*;
import org.springframework.stereotype.*;

@Service
@RequiredArgsConstructor
public class EasyPuzzle implements GameLevelContract {

    private final Puzzle puzzle;

    @Value("${game.level.easy.range.min}")
    private int minChars;

    @Value("${game.level.easy.range.max}")
    private int maxChars;

    @Value("${game.level.easy.path}")
    private String easyPath;

    @Override
    public int getWordsNum() {
        return puzzle.getWordsNum(minChars, maxChars);
    }

    @Override
    public String constructPath() {
        return puzzle.constructPath(easyPath, getWordsNum());
    }

    @Override
    public String constructPath(int wordsNum) {
        return puzzle.constructPath(easyPath, wordsNum);
    }

    @Override
    public Puzzle_Answers getPuzzleToCorrespondingAnswers() {
        Puzzle_Answers puzzle_answers = new Puzzle_Answers();

        while (puzzle_answers.getPuzzle() == null) {
            puzzle_answers = puzzle.getRegexToMatchingStringsNum(constructPath(), GameLevel.EASY);
        }
        return puzzle_answers;
    }
}
