
    import java.util.*;

    class Analytics {

        Map<String, Integer> pageViews = new HashMap<>();
        Map<String, Set<String>> uniqueVisitors = new HashMap<>();
        Map<String, Integer> trafficSources = new HashMap<>();

        public void processEvent(String url, String userId, String source) {

            pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

            uniqueVisitors.putIfAbsent(url, new HashSet<>());
            uniqueVisitors.get(url).add(userId);

            trafficSources.put(source, trafficSources.getOrDefault(source, 0) + 1);
        }

        public List<String> topPages(int k) {

            PriorityQueue<Map.Entry<String, Integer>> pq =
                    new PriorityQueue<>(Map.Entry.comparingByValue());

            for (var e : pageViews.entrySet()) {

                pq.offer(e);

                if (pq.size() > k)
                    pq.poll();
            }

            List<String> result = new ArrayList<>();

            while (!pq.isEmpty())
                result.add(pq.poll().getKey());

            Collections.reverse(result);
            return result;
        }
    }

