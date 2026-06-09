package game.word.guess.controller;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.service.*;
import lombok.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class RestController_
{
    private final GameUtilityService gameUtilityService;

    @GetMapping("/puzzle/{gameLevel}")
    public ResponseEntity<?> puzzle (@PathVariable GameLevel gameLevel) {
        return ResponseEntity.ok(gameUtilityService.getRegexToMatchingStringsNum(gameLevel));
    }

    @PostMapping("/answers")
    public ResponseEntity<?> getPuzzleResult (@RequestBody Puzzle_Answers puzzle_answers) {
        return ResponseEntity.ok(gameUtilityService.getPuzzleResults(puzzle_answers));
    }

}
