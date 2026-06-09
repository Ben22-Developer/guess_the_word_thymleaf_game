package game.word.guess.service;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.service.puzzle.*;
import game.word.guess.service.puzzle.contract.*;
import jakarta.annotation.*;
import lombok.*;
import org.springframework.stereotype.*;

import java.util.*;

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

    public Puzzle_Answers getRegexToMatchingStringsNum (GameLevel gameLevel)
    {
        return switch (gameLevel)
        {
            case EASY -> easy.getPuzzleToCorrespondingAnswers();
            case MEDIUM -> medium.getPuzzleToCorrespondingAnswers();
            case HARD -> hard.getPuzzleToCorrespondingAnswers();
        };

    }


}
