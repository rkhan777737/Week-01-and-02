import java.util.*;

public class PlagiarismChecker {
    private Map<String, Set<String>> ngramIndex = new HashMap<>();

    public void indexDoc(String docId, String text) {
        String[] words = text.toLowerCase().split(" ");
        for (int i = 0; i < words.length - 2; i++) { // 3-grams
            String gram = words[i] + " " + words[i+1] + " " + words[i+2];
            ngramIndex.computeIfAbsent(gram, k -> new HashSet<>()).add(docId);
        }
    }

    public void analyze(String text) {
        String[] words = text.toLowerCase().split(" ");
        Map<String, Integer> matches = new HashMap<>();
        int totalGrams = words.length - 2;

        for (int i = 0; i < totalGrams; i++) {
            String gram = words[i] + " " + words[i+1] + " " + words[i+2];
            if (ngramIndex.containsKey(gram)) {
                for (String id : ngramIndex.get(gram)) {
                    matches.put(id, matches.getOrDefault(id, 0) + 1);
                }
            }
        }

        matches.forEach((id, count) -> {
            System.out.println("Similarity with " + id + ": " + (count * 100 / totalGrams) + "%");
        });
    }

    public static void main(String[] args) {
        PlagiarismChecker pc = new PlagiarismChecker();
        pc.indexDoc("DocA", "this is a very original essay about java");
        pc.analyze("this is a very original piece of text");
    }
}
