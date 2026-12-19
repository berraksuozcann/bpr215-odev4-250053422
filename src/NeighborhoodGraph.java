
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class NeighborhoodGraph {

    private Map<String, List<String>> adjacency;

    public NeighborhoodGraph() {
        adjacency = new HashMap<>();
    }

    public void addNeighborhood(String name) {
        adjacency.putIfAbsent(name, new ArrayList<>());
    }

    public void addRoad(String a, String b) {

        if (!adjacency.containsKey(a) || !adjacency.containsKey(b)) {
            throw new IllegalArgumentException("Neighborhood not found.");
        }

        adjacency.get(a).add(b);
        adjacency.get(b).add(a);
    }

    public void removeRoad(String a, String b) {

        if (!adjacency.containsKey(a) || !adjacency.containsKey(b)) {
            throw new IllegalArgumentException("Neighborhood not found.");
        }

        adjacency.get(a).remove(b);
        adjacency.get(b).remove(a);
    }

    public List<String> bfsOrder(String start) {

        if (!adjacency.containsKey(start)) {
            throw new IllegalArgumentException("Neighborhood not found.");
        }

        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {

            String current = queue.remove();
            order.add(current);

            for (String neighbor : adjacency.get(current)) {

                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        return order;
    }

    public List<String> dfsOrder(String start) {

        if (!adjacency.containsKey(start)) {
            throw new IllegalArgumentException("Neighborhood not found.");
        }

        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();

        dfsRecursive(start, visited, order);

        return order;
    }

    private void dfsRecursive(
            String current,
            Set<String> visited,
            List<String> order) {

        visited.add(current);
        order.add(current);

        for (String neighbor : adjacency.get(current)) {

            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, order);
            }
        }
    }

    public List<String> shortestPath(String from, String to) {

        if (!adjacency.containsKey(from) || !adjacency.containsKey(to)) {
            throw new IllegalArgumentException("Neighborhood not found.");
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> previous = new HashMap<>();

        visited.add(from);
        queue.add(from);

        while (!queue.isEmpty()) {

            String current = queue.remove();

            if (current.equals(to)) {
                break;
            }

            for (String neighbor : adjacency.get(current)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    previous.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        if (!visited.contains(to)) {
            return new ArrayList<>();
        }

        List<String> path = new ArrayList<>();
        String current = to;

        while (current != null) {
            path.add(0, current);
            current = previous.get(current);
        }

        return path;
    }
}
