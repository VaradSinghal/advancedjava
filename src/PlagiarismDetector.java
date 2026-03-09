import java.util.*;

public class PlagiarismDetector {

    HashMap<String, Set<String>> index = new HashMap<>();
    int N = 5;

    public void addDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i <= words.length - N; i++) {

            String gram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + N));

            index.putIfAbsent(gram, new HashSet<>());
            index.get(gram).add(docId);
        }
    }

    public void analyze(String docId, String text) {

        String[] words = text.split(" ");
        HashMap<String, Integer> matchCount = new HashMap<>();

        for (int i = 0; i <= words.length - N; i++) {

            String gram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + N));

            if (index.containsKey(gram)) {

                for (String doc : index.get(gram)) {

                    matchCount.put(doc,
                            matchCount.getOrDefault(doc, 0) + 1);
                }
            }
        }

        System.out.println(matchCount);
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        detector.addDocument("essay1",
                "machine learning is a powerful technology in modern world");

        detector.analyze("essay2",
                "machine learning is a powerful technology used everywhere");
    }
}