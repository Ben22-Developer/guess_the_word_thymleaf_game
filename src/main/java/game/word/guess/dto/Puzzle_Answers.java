package game.word.guess.dto;

import lombok.*;

import java.util.*;

@Data
public class Puzzle_Answers {

    private String puzzle;
    private List<String> answers;
}
