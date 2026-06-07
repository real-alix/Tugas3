import java.util.*;

public class BFSGraph {
    private Map<String, List<String>> graph = new HashMap<>();
    public void addEdge(String source, String destination){
        graph.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
    }
    public void bfs(String start, String target){
        Queue<String> queu = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queu.add(start);
        visited.add(start);

        while (!queu.isEmpty()) {
            String current = queu.poll();
            System.out.println("Mengunjungi : " + current);

            if (current.equals(target)) {
                System.out.println("Node ditemukan " + current);
                return;
            }

            for (String neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)){
                    visited.add(neighbor);
                    queu.add(neighbor);
                }
            }
        }
        System.out.println("Node tidak ditemukan");
    }

    public static void main(String[] args) {
        BFSGraph g = new BFSGraph();

        g.addEdge("a0", "a1");
        g.addEdge("a0", "a2");
        g.addEdge("a1", "a3");
        g.addEdge("a1", "a4");
        g.addEdge("a2", "a5");
        g.addEdge("a2", "a6");
        g.addEdge("a3", "a7");
        g.addEdge("a4", "a8");
        g.addEdge("a5", "a9");

        String target ="a8";
        g.bfs("a0", target);
    }
}
