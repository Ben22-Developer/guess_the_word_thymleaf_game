package game.word.guess.service;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.service.puzzle.init.*;
import game.word.guess.service.puzzle.level.contract.*;
import game.word.guess.service.puzzle.result.*;
import jakarta.annotation.*;
import lombok.*;
import org.springframework.stereotype.*;

@Service
@RequiredArgsConstructor
public class GameUtilityService {

    private final Puzzle puzzle;

    @Resource(name = "easyPuzzle")
    private GameLevelContract easy;

    @Resource(name = "mediumPuzzle")
    private GameLevelContract medium;

    @Resource(name = "hardPuzzle")
    private GameLevelContract hard;

    private final PuzzleResultService puzzleResultService;

    public Puzzle_Answers getRegexToMatchingStringsNum (GameLevel gameLevel)
    {
        return switch (gameLevel)
        {
            case EASY -> easy.getPuzzleToCorrespondingAnswers();
            case MEDIUM -> medium.getPuzzleToCorrespondingAnswers();
            case HARD -> hard.getPuzzleToCorrespondingAnswers();
        };
    }

    public PuzzleResultDTO getPuzzleResults (Puzzle_Answers puzzle_answers)
    {
        return switch (puzzle_answers.getGameLevel())
        {
            case EASY -> puzzleResultService.getPuzzleResult(puzzle_answers, easy, puzzle_answers.getGameLevel());
            case MEDIUM -> puzzleResultService.getPuzzleResult(puzzle_answers, medium, puzzle_answers.getGameLevel());
            case HARD -> puzzleResultService.getPuzzleResult(puzzle_answers, hard, puzzle_answers.getGameLevel());
        };
    }
}
