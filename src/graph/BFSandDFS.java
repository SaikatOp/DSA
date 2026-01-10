package graph;
import java.util.*;

public class BFSandDFS<T> {

    private Map<T, List<T>> adj;

    BFSandDFS() {
        adj = new HashMap<>();
    }

    void addVertex(T v) {
        adj.putIfAbsent(v, new ArrayList<>());
    }

    void addEdge(T u, T v) {
        adj.putIfAbsent(u, new ArrayList<>());
        adj.putIfAbsent(v, new ArrayList<>());

        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    void bfs(T start) {
        Set<T> visited = new HashSet<>();
        Queue<T> q = new LinkedList<>();

        visited.add(start);
        q.add(start);

        System.out.print("BFS: ");
        while (!q.isEmpty()) {
            T node = q.poll();
            System.out.print(node + " ");

            for (T neigh : adj.get(node)) {
                if (!visited.contains(neigh)) {
                    visited.add(neigh);
                    q.add(neigh);
                }
            }
        }
        System.out.println();
    }

    void dfsUtil(T node, Set<T> visited) {
        visited.add(node);
        System.out.print(node + " ");

        for (T neigh : adj.get(node)) {
            if (!visited.contains(neigh)) {
                dfsUtil(neigh, visited);
            }
        }
    }

    void dfs(T start) {
        Set<T> visited = new HashSet<>();
        System.out.print("DFS: ");
        dfsUtil(start, visited);
        System.out.println();
    }

    public static void main(String[] args) {

        BFSandDFS<Integer> g = new BFSandDFS<>();

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);

        g.bfs(0);
        g.dfs(0);
    }
}
