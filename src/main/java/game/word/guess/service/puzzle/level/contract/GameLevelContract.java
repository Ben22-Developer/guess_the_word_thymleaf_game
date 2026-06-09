package game.word.guess.service.puzzle.level.contract;

import game.word.guess.dto.*;


public interface GameLevelContract {
    int getWordsNum();
    String constructPath();
    String constructPath(int wordsNum);
    Puzzle_Answers getPuzzleToCorrespondingAnswers();
}
