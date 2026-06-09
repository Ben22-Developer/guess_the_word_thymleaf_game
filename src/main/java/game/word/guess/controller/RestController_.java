package game.word.guess.controller;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;
import game.word.guess.service.*;
import lombok.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequiredArgsConstructor
public class RestController_
{
    private final GameUtilityService gameUtilityService;

    @GetMapping("/puzzle/{gameLevel}")
    public Puzzle_Answers getRegexToMatchingStringsNum (@PathVariable GameLevel gameLevel) {
        return gameUtilityService.getRegexToMatchingStringsNum(gameLevel);
    }

//    @PostMapping("/answers")

}
