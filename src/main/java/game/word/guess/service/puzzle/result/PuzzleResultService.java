package game.word.guess.service.puzzle.result;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.repository.*;
import game.word.guess.service.puzzle.level.contract.*;
import lombok.*;
import org.springframework.stereotype.*;

import java.security.*;
import java.util.*;

@Service
@RequiredArgsConstructor
public class PuzzleResultService {

    private final RetrieveFileStrings retrieveFileStrings;

    private final List<String> wonMsgs = List.of("Excellent let's try another round!");

    private final List<String> intermediateMsgs = List.of("You was already there let's try another round!");

    private final List<String> failMsgs = List.of("Never give up that easily, let's try another round!!");

    public PuzzleResultDTO getPuzzleResult (Puzzle_Answers puzzle_answers, GameLevelContract gameLevelContract, GameLevel gameLevel) {

        List<String> stringsInFile = retrieveFileStrings.readStringsInFile(gameLevelContract.constructPath(puzzle_answers.getPuzzle().replace(" ", "").length()));

        double score = getScore(puzzle_answers, stringsInFile);
        PuzzleResultEnum puzzleResultEnum = getPuzzleResultEnum(score);
        String message = getMessage(puzzleResultEnum);

        return getPuzzleResultDTO(puzzleResultEnum, score, message, gameLevel);
    }

    private double getScore (Puzzle_Answers puzzle_answers, List<String> stringsInFile)
    {
        Set<String> answersSet = new HashSet<>(puzzle_answers.getAnswers().stream().parallel().map(String::toLowerCase).toList());

        int total = puzzle_answers.getAnswers().size();

        String puzzle = puzzle_answers.getPuzzle().replace("_ ", "[a-z]");

        int score = 0;

        for (String string : stringsInFile) {

            if (answersSet.contains(string) && string.matches(puzzle))
                score += 1;
        }
        return ((double) score/total) * 100;
    }



    private PuzzleResultEnum getPuzzleResultEnum (double score)
    {
        if (score < 50)
            return PuzzleResultEnum.FAIL;

        else if (score >= 50 && score < 70)
            return PuzzleResultEnum.INTERMEDIATE;

        else
            return PuzzleResultEnum.WON;
    }

    private String getMessage (PuzzleResultEnum puzzleResultEnum)
    {
        SecureRandom secureRandom = new SecureRandom();
        return switch (puzzleResultEnum) {
            case PuzzleResultEnum.FAIL -> failMsgs.get(secureRandom.nextInt(failMsgs.size()));
            case PuzzleResultEnum.INTERMEDIATE -> intermediateMsgs.get(secureRandom.nextInt(intermediateMsgs.size()));
            case PuzzleResultEnum.WON -> wonMsgs.get(secureRandom.nextInt(wonMsgs.size()));
        };
    }

    private PuzzleResultDTO getPuzzleResultDTO (PuzzleResultEnum puzzleResultEnum, double score, String message, GameLevel gameLevel)
    {
        PuzzleResultDTO puzzleResultDTO = new PuzzleResultDTO();

        puzzleResultDTO.setResultEnum(puzzleResultEnum);
        puzzleResultDTO.setScore(score);
        puzzleResultDTO.setMessage(message);
        puzzleResultDTO.setGameLevel(gameLevel);

        return puzzleResultDTO;
    }
}
