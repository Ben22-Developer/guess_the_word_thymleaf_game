package game.word.guess.controller;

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

    @GetMapping("/regex/{gameLevel}")
    public HashMap<String, Integer> getRegexToMatchingStringsNum (@PathVariable GameLevel gameLevel) {
        return gameUtilityService.getRegexToMatchingStringsNum(gameLevel);
    }

//    @PostMapping("/answers")

}
