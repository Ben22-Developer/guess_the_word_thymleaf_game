package game.word.guess.dto;

import game.word.guess.enum_.*;
import lombok.*;

import java.util.*;

@Data
public class Puzzle_Answers {

    private String puzzle;
    private List<String> answers;
    private GameLevel gameLevel;
}
