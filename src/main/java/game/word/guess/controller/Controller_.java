package game.word.guess.controller;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import lombok.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.ui.*;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class Controller_ {

    private final RestController_ restController;

    @GetMapping("")
    public String welcomePage (Model model) {
        return "welcome-page";
    }

    @GetMapping("/start/game")
    public String startGame (Model model, @RequestParam(name = "game-level", defaultValue = "EASY", required = false) String gameLevel) {

        ResponseEntity<Puzzle_Answers> entity = (ResponseEntity<Puzzle_Answers>) restController.puzzle(GameLevel.valueOf(gameLevel));

        Puzzle_Answers puzzle_Answers = entity.getBody();

        model.addAttribute("puzzle_Answers", puzzle_Answers);

        System.out.println(puzzle_Answers.hashCode());

        return "game";
    }

    @PostMapping("/submit/answers")
    public String gameSubmit (Model model, @ModelAttribute Puzzle_Answers puzzle_Answers) {

        System.out.println(puzzle_Answers.hashCode());

        System.out.println(puzzle_Answers);

        ResponseEntity<PuzzleResultDTO> puzzleResultDTOResponseEntity = (ResponseEntity<PuzzleResultDTO>) restController.getPuzzleResult(puzzle_Answers);

        model.addAttribute("puzzleResultDTO", puzzleResultDTOResponseEntity.getBody());

        return "results";
    }
}
