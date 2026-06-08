package game.word.guess.repository;

import org.springframework.stereotype.*;

import java.io.*;
import java.util.*;

@Repository
public class RetrieveFileStrings {

    public List<String> readStringsInFile (String path)
    {
        try (FileReader fileReader = new FileReader(path))
        {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            return readStringsInFile(bufferedReader);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private List<String> readStringsInFile (BufferedReader bufferedReader) throws IOException {

        List<String> strings = new ArrayList<>();
        String string = bufferedReader.readLine();

        while (string != null) {
            strings.add(string);
            string = bufferedReader.readLine();
        }
        return strings;
    }
}
