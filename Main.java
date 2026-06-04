import java.util.*;

class UnionFind {
    int[] parent, rank;

    UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;
    }

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }

    boolean union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa == pb)
            return false;

        if (rank[pa] < rank[pb])
            parent[pa] = pb;
        else if (rank[pa] > rank[pb])
            parent[pb] = pa;
        else {
            parent[pb] = pa;
            rank[pa]++;
        }

        return true;
    }
}

public class Main {

    static void kruskal(int n, int[][] edges) {

        Arrays.sort(edges, (a, b) -> a[0] - b[0]);

        UnionFind uf = new UnionFind(n);

        int totalCost = 0;

        System.out.println("MST Edges:");

        for (int[] e : edges) {

            if (uf.union(e[1], e[2])) {

                System.out.println(
                        e[1] + " -- " + e[2] + " : " + e[0]);

                totalCost += e[0];
            }
        }

        System.out.println("Total Cost = " + totalCost);
    }

    public static void main(String[] args) {

        int n = 7;

        int[][] edges = {
                {4, 4, 3},
                {5, 6, 4},
                {7, 0, 3},
                {8, 0, 1},
                {9, 3, 2},
                {10, 0, 2},
                {11, 1, 2},
                {9, 0, 5},
                {12, 2, 5},
                {14, 0, 6}
        };

        System.out.println("BANGALORE METRO PHASE-3 MST");
        kruskal(n, edges);
    }
}