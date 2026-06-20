import java.util.*;

// Edge class
class Edge implements Comparable<Edge> {
    int src, dest, cost;

    public Edge(int src, int dest, int cost) {
        this.src = src;
        this.dest = dest;
        this.cost = cost;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.cost, other.cost);
    }
}

// Union-Find class
class UnionFind {
    int[] parent;
    int[] rank;

    public UnionFind(int n) {
        parent = new int[n + 1];
        rank = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // Find with path compression
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union by rank
    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY)
            return false;

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        }
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        }
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }

        return true;
    }
}

// Main class
public class UrbanAI_Kruskal {

    public static void main(String[] args) {

        int V = 6;

        // Use ArrayList directly
        ArrayList<Edge> edges = new ArrayList<Edge>();

        // Roads with costs
        edges.add(new Edge(1, 2, 4));
        edges.add(new Edge(2, 3, 5));
        edges.add(new Edge(3, 4, 6));
        edges.add(new Edge(4, 5, 7));
        edges.add(new Edge(5, 6, 8));
        edges.add(new Edge(1, 4, 9));
        edges.add(new Edge(2, 5, 10));
        edges.add(new Edge(3, 6, 12));

        // Sort edges
        Collections.sort(edges);

        UnionFind uf = new UnionFind(V);

        int mstCost = 0;

        ArrayList<Edge> mstEdges = new ArrayList<Edge>();

        System.out.println("Step\tRoad\tCost");

        int step = 1;

        for (Edge e : edges) {

            System.out.println(
                    step + "\t(" +
                    e.src + "-" +
                    e.dest + ")\t" +
                    e.cost);

            step++;

            if (uf.union(e.src, e.dest)) {
                mstEdges.add(e);
                mstCost += e.cost;
            }

            if (mstEdges.size() == V - 1)
                break;
        }

        System.out.println("\nMST Edges Chosen:");

        for (Edge e : mstEdges) {
            System.out.println(
                    "(" + e.src + "-" +
                    e.dest + ") Cost = " +
                    e.cost);
        }

        System.out.println(
                "\nTotal MST Cost = " +
                mstCost + " units");
    }
}