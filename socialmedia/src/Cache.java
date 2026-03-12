import java.util.*;

class Cache {

    LinkedHashMap<String, String> L1 =
            new LinkedHashMap<>(10000, 0.75f, true) {
                protected boolean removeEldestEntry(Map.Entry e) {
                    return size() > 10000;
                }
            };

    LinkedHashMap<String, String> L2 =
            new LinkedHashMap<>(100000, 0.75f, true) {
                protected boolean removeEldestEntry(Map.Entry e) {
                    return size() > 100000;
                }
            };

    Map<String, String> database = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id))
            return "L1 HIT";

        if (L2.containsKey(id)) {
            String video = L2.get(id);
            L1.put(id, video);
            return "L2 HIT → promoted to L1";
        }

        String video = database.get(id);

        if (video != null)
            L2.put(id, video);

        return "DB HIT → added to L2";
    }
}