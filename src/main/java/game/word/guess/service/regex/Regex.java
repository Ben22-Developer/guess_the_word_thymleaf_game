package game.word.guess.service.regex;

import game.word.guess.repository.*;
import lombok.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.*;

import java.io.*;
import java.security.*;
import java.util.*;

@Service
@RequiredArgsConstructor
public class Regex {

    @Value("${game.path-post-fix}")
    private String pathPostFix;
    private final RetrieveFileStrings retrieveFileStrings;


    public int getWordsNum (int minChars, int maxChars) {
        return new SecureRandom().nextInt(minChars, maxChars+1);
    }

    public String constructPath (String unCompletedPath, int wordsNum) {
        return unCompletedPath+"\\"+wordsNum+" "+pathPostFix;
    }

    public HashMap<String, Integer> getRegexToMatchingStringsNum(String path)
    {
        List<String> stringsInFile = retrieveFileStrings.readStringsInFile(path);
        return new RegexSeeker().getRegexToMatchingStringsNum(stringsInFile);
    }
}
