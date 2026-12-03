import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Unit 8 Lab: Campus Navigation System.
 * Buildings are vertices and walking paths are undirected edges.
 */
public class Unit8Project {

    // Each building maps to a list of its neighboring buildings.
    private Map<String, List<String>> graph = new HashMap<>();

    public String getUnitName() {
        return "Unit 8 Project";
    }

    // Add a new building with an empty neighbor list, without duplicates.
    public void addBuilding(String building) {
        graph.putIfAbsent(building, new ArrayList<>());
    }

    // Connect two buildings in both directions, creating them if needed.
    public void addPath(String from, String to) {
        addBuilding(from);
        addBuilding(to);

        if (!graph.get(from).contains(to)) {
            graph.get(from).add(to);
        }
        if (!graph.get(to).contains(from)) {
            graph.get(to).add(from);
        }
    }

    // Return neighbors, or an empty list if the building is unknown.
    public List<String> getNeighbors(String building) {
        if (!graph.containsKey(building)) {
            return new ArrayList<>();
        }
        return graph.get(building);
    }

    // Use breadth-first search (BFS) to see if the goal is reachable.
    public boolean hasPath(String start, String goal) {
        if (!graph.containsKey(start) || !graph.containsKey(goal)) {
            return false;
        }

        // A building can always reach itself if it exists.
        if (start.equals(goal)) {
            return true;
        }

        // The queue handles FIFO exploration; visited prevents repeats.
        Queue<String> toVisit = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        toVisit.add(start);
        visited.add(start);

        while (!toVisit.isEmpty()) {
            String current = toVisit.remove();
            if (current.equals(goal)) {
                return true;
            }

            for (String neighbor : graph.get(current)) {
                if (visited.add(neighbor)) {
                    toVisit.add(neighbor);
                }
            }
        }
        return false;
    }

    // Return the total number of distinct buildings.
    public int size() {
        return graph.size();
    }

    public static void main(String[] args) {
        Unit8Project app = new Unit8Project();

        app.addBuilding("Library");
        app.addBuilding("Science Hall");
        app.addBuilding("Gym");
        app.addBuilding("Cafeteria");

        app.addPath("Library", "Science Hall");
        app.addPath("Science Hall", "Gym");
        app.addPath("Gym", "Cafeteria");

        System.out.println("Number of buildings: " + app.size());
        System.out.println("Neighbors of Library: " + app.getNeighbors("Library"));
        System.out.println("Neighbors of Science Hall: " + app.getNeighbors("Science Hall"));
        System.out.println("Path from Library to Gym: " + app.hasPath("Library", "Gym"));
        System.out.println("Path from Library to Cafeteria: " + app.hasPath("Library", "Cafeteria"));
        System.out.println("Path from Library to Unknown: " + app.hasPath("Library", "Unknown"));
    }
}
