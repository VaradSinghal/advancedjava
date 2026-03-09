import java.util.*;

public class RealTimeAnalyticsDashboard {

    HashMap<String, Integer> pageViews = new HashMap<>();
    HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();
    HashMap<String, Integer> trafficSource = new HashMap<>();

    public void processEvent(String url, String userId, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        trafficSource.put(source,
                trafficSource.getOrDefault(source, 0) + 1);
    }

    public void getDashboard() {

        System.out.println("Page Views: " + pageViews);
        System.out.println("Unique Visitors: " + uniqueVisitors);
        System.out.println("Traffic Sources: " + trafficSource);
    }

    public static void main(String[] args) {

        RealTimeAnalyticsDashboard dashboard =
                new RealTimeAnalyticsDashboard();

        dashboard.processEvent("/news", "u1", "google");
        dashboard.processEvent("/news", "u2", "facebook");
        dashboard.processEvent("/sports", "u3", "direct");

        dashboard.getDashboard();
    }
}