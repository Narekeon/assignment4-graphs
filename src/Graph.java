import java.util.*;

public class Graph {
    private Map<Integer, List<Vertex>> adjacencyList;
    private Map<Integer, Vertex> vertices;

    public Graph() {
        this.adjacencyList = new HashMap<>();
        this.vertices = new HashMap<>();
    }

    public void addVertex(Vertex v) {
        vertices.put(v.getId(), v);
        adjacencyList.putIfAbsent(v.getId(), new LinkedList<>());
    }

    public void addEdge(int from, int to) {
        if (!vertices.containsKey(from)) addVertex(new Vertex(from));
        if (!vertices.containsKey(to)) addVertex(new Vertex(to));

        adjacencyList.get(from).add(vertices.get(to));

    }

    public void bfs(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (Vertex neighbor : adjacencyList.getOrDefault(current, new ArrayList<>())) {
                if  (!visited.contains(neighbor.getId())) {
                    visited.add(neighbor.getId());
                    queue.add(neighbor.getId());
                }
            }
        }
    }

    public void dfs(int start) {
        Set<Integer> visited = new HashSet<>();
        dfsRecursive(start, visited);
    }

    private void dfsRecursive(int current, Set<Integer> visited) {
        visited.add(current);
        System.out.print(current + " ");

        for (Vertex neighbor : adjacencyList.getOrDefault(current, new ArrayList<>())) {
            if (!visited.contains(neighbor.getId())) {
                dfsRecursive(neighbor.getId(), visited);
            }
        }
    }

    public void printGraph() {
        for (int id : adjacencyList.keySet()) {
            System.out.print("Vertex " + id + " is connected to: ");
            for (Vertex neighbor : adjacencyList.get(id)) {
                System.out.print(neighbor.getId() + " ");
            }
            System.out.println();
        }
    }

    public int getVerticesCount() {
        return vertices.size();
    }
}

