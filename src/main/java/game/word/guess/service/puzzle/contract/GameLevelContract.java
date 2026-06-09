package game.word.guess.service.puzzle.contract;

import game.word.guess.dto.*;


public interface GameLevelContract {
    int getWordsNum();
    String constructPath();
    Puzzle_Answers getPuzzleToCorrespondingAnswers();
}
