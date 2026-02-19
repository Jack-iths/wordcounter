import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws Exception {
        String text = readInput(args);
        String[] words = splitIntoWords(text);

        int totalWords = words.length;
        int uniqueWords = countUnique(words);

        System.out.println("Total words: " + totalWords);
        System.out.println("Unique words: " + uniqueWords);
    }

    static String readInput(String[] args) throws IOException {
        if (args.length > 0) {
            return String.join(" ", args);
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(line);
        }
        return sb.toString();
    }

    static String[] splitIntoWords(String text) {
        // TODO: handle multiple spaces, punctuation, and case normalization.
        return text.split(" ");
    }

    static int countUnique(String[] words) {
        // TODO: ignore empty tokens and handle case-insensitive counting.
        Set<String> unique = new HashSet<>();
        for (String word : words) {
            unique.add(word);
        }
        return unique.size();
    }
}
