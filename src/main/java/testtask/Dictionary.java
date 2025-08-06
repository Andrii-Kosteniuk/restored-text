package testtask;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

import static java.util.stream.Collectors.*;

public class Dictionary {
    private final Map<Integer, Set<String>> dict;
    private final Set<String> words;

    public Dictionary(String path) {
        List<String> rawLines;
        try {
            rawLines = Files.readAllLines(Paths.get(path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.words = rawLines.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(toSet());

        this.dict = words.stream()
                .collect(groupingBy(
                        w -> w.replace(" ", "").length(),
                        HashMap::new,
                        toSet()
                ));
    }

    public Map<Integer, Set<String>> getDict() {
        return dict;
    }

    public Set<String> getWords() {
        return words;
    }
}
