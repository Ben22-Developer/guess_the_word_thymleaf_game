package game.word.guess.service.puzzle.init;

import game.word.guess.dto.*;
import game.word.guess.enum_.*;

import java.security.*;
import java.util.*;
import java.util.stream.*;

public class PuzzleSeeker {

    private final HashMap<String, String> formatToRegexMap = new HashMap<>();
    private String word;

    public Puzzle_Answers getRegexToMatchingStringsNum (List<String> words, GameLevel gameLevel)
    {
        List<String> word0s_1sList = getWord0s_1s(words.getFirst().length());
        setRandomWord(words);

        for (String word0s_1s : word0s_1sList) {
            permutate(String.valueOf(word0s_1s.charAt(0)), getCharactersNotAtStringCurrIndex(word0s_1s,0));
        }

        return getMatchingRegexStringsNum(words, gameLevel);
    }

    private List<String> getWord0s_1s (int wordLength) {
        List<String> word0s_1sList = new ArrayList<>();
        StringBuilder word0s_1s = getWord1s(wordLength);

        for (int i = 0; i < wordLength-1; i++) {
            word0s_1s.replace(i, i+1, "0");
            word0s_1sList.add(word0s_1s.toString());
        }

        return word0s_1sList;
    }

    private StringBuilder getWord1s (int wordLength) {

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < wordLength; i++)
            builder.append("1");

        return builder;
    }

    private void setRandomWord (List<String> words) {
        this.word = words.get( new SecureRandom().nextInt(words.size()) );
    }

    private void permutate (String stringToBeginWith, List<Character> characters)
    {
        StringBuilder builder = new StringBuilder(stringToBeginWith);
        String charactersString = getStringFromCharacters(characters);

        if ((stringToBeginWith.matches("[1]{2,}") && charactersString.matches("[1]{2,}")) ||
                (stringToBeginWith.matches("[0]{2,}") && charactersString.matches("[0]{2,}")) ||
                characters.size() == 1)
        {
            String format = stringToBeginWith + charactersString;

            if (formatToRegexMap.containsKey(format))
                return;

            formatToRegexMap.put(format, getRegex(format, "[a-z]"));
            return;
        }

        for (int i = 0; i < charactersString.length(); i++) {
            List<Character> characters1 = getCharactersNotAtStringCurrIndex(charactersString, i);
            builder.append(charactersString.charAt(i));
            permutate(stringToBeginWith+charactersString.charAt(i), characters1);
        }
    }

    private List<Character> getCharactersNotAtStringCurrIndex (String string, int currIndex)
    {
        List<Character> characters = new ArrayList<>();

        for (int i = 0; i < string.length(); i++) {

            if (i == currIndex)
                continue;
            characters.add(string.charAt(i));
        }

        return characters;
    }

    private String getStringFromCharacters (List<Character> characters)
    {
        StringBuilder builder = new StringBuilder();
        characters.forEach(builder::append);
        return builder.toString();
    }

    private String getRegex (String format, String char0Replacement) // ex: replace "0" by "[a-z]"
    {
        StringBuilder builder = new StringBuilder();

        for (int i = 0; i < format.length(); i++) {

            if (String.valueOf(format.charAt(i)).equals("0"))
                builder.append(char0Replacement);
            else
                builder.append(word.charAt(i));
        }
        return builder.toString();
    }

    private Puzzle_Answers getMatchingRegexStringsNum (List<String> strings, GameLevel gameLevel)
    {
        List <String> keys = formatToRegexMap.keySet().stream().parallel().collect(Collectors.toList());

        Collections.shuffle(keys);

        Puzzle_Answers puzzleAnswers = new Puzzle_Answers();

        for (String key : keys){

            String regex = formatToRegexMap.get(key);

            List<String> matches = getMatchingRegexStrings(strings, regex);

            if (matches.size() > 2) {
                System.out.println("Matches: " + matches);
                setPuzzleData(puzzleAnswers, regex, matches.size(), gameLevel);
                break;
            }
        }
        return puzzleAnswers;
    }

    private List<String> getMatchingRegexStrings (List<String> strings, String regex)
    {
        return strings
                .stream()
                .parallel()
                .filter(e -> e.matches(regex))
                .collect(Collectors.toUnmodifiableList());
    }

    private void setPuzzleData (Puzzle_Answers puzzleAnswers, String puzzle, int possibleAnswerNum, GameLevel gameLevel)
    {
        List<String> answers = new ArrayList<>();
        possibleAnswerNum = possibleAnswerNum >= 5 ? 5 : possibleAnswerNum;

        for (int i = 0; i < possibleAnswerNum; i++)
            answers.add("");

        puzzleAnswers.setAnswers(answers);
        puzzleAnswers.setPuzzle(puzzle.replace("[a-z]", "_ "));
        puzzleAnswers.setGameLevel(gameLevel);
    }
}
