public class Experiment {
    public void runTraversals(Graph g, int startNode) {
        System.out.println("BFS order:");
        long startTime = System.nanoTime();
        g.bfs(startNode);
        long endTime = System.nanoTime();
        System.out.println("\nBFS Time: " + (endTime - startTime) + " ns");

        System.out.println("DFS order:");
        startTime = System.nanoTime();
        g.dfs(startNode);
        endTime = System.nanoTime();
        System.out.println("\nDFS Time: " + (endTime - startTime) + " ns");
    }

    public void runMultipleTests() {
        int[] sizes = {10, 30, 100};
        for (int size : sizes) {
            System.out.println("\n--- Testing Graph with " + size + " vertices ---");
            Graph g = new Graph();
            for (int i = 0; i < size; i++) {
                g.addEdge(i, (i + 1) % size);
                g.addEdge(i, (i + 2) % size);
            }
            runTraversals(g, 0);
        }
    }
}
