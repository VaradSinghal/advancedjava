import java.util.*;

public class AutocompleteSystem {

    HashMap<String, Integer> frequency = new HashMap<>();

    public void addQuery(String query) {
        frequency.put(query,
                frequency.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {

        List<String> result = new ArrayList<>();

        for (String q : frequency.keySet()) {
            if (q.startsWith(prefix))
                result.add(q);
        }

        result.sort((a, b) ->
                frequency.get(b) - frequency.get(a));

        return result.subList(0, Math.min(5, result.size()));
    }

    public static void main(String[] args) {

        AutocompleteSystem ac = new AutocompleteSystem();

        ac.addQuery("java tutorial");
        ac.addQuery("javascript course");
        ac.addQuery("java collections");

        System.out.println(ac.search("jav"));
    }
}