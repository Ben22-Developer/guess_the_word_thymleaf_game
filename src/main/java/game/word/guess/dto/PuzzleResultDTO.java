package game.word.guess.dto;

import game.word.guess.enum_.*;
import lombok.*;

@Data
public class PuzzleResultDTO {

     private PuzzleResultEnum resultEnum;
     private double score;
     private String message;
     private GameLevel gameLevel;
}
