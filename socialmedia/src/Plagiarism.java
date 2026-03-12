
    import java.util.*;

    class PlagiarismDetector {

        private Map<String, Set<String>> ngramIndex = new HashMap<>();
        private int N = 5;

        public void addDocument(String docId, String text) {

            String[] words = text.split(" ");

            for (int i = 0; i <= words.length - N; i++) {

                String gram = String.join(" ",
                        Arrays.copyOfRange(words, i, i + N));

                ngramIndex.putIfAbsent(gram, new HashSet<>());
                ngramIndex.get(gram).add(docId);
            }
        }

        public Map<String, Integer> analyze(String text) {

            Map<String, Integer> matches = new HashMap<>();
            String[] words = text.split(" ");

            for (int i = 0; i <= words.length - N; i++) {

                String gram = String.join(" ",
                        Arrays.copyOfRange(words, i, i + N));

                if (ngramIndex.containsKey(gram)) {
                    for (String doc : ngramIndex.get(gram)) {
                        matches.put(doc, matches.getOrDefault(doc, 0) + 1);
                    }
                }
            }

            return matches;
        }
    }

