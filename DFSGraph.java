import java.util.*;

public class DFSGraph {

    private Map<String, List<String>> graph = new HashMap<>();
    private Set<String> visited = new HashSet<>();

    public void addEdge(String source, String destination){
        graph.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
    }

    public boolean dfs(String node, String target){
        if (node.equals(target)){
            System.out.println("Node ditemukan: " + node);
            return true;
        }

        visited.add(node);
        System.out.println("Mengunjungi : " + node);

        for (String neighbor : graph.getOrDefault(node, new ArrayList<>())){
            if (!visited.contains(neighbor)) {
                if (dfs(neighbor, target)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] arg) {

        DFSGraph g = new DFSGraph();

        g.addEdge("a0", "a1");
        g.addEdge("a0", "a2");
        g.addEdge("a1", "a3");
        g.addEdge("a1", "a4");
        g.addEdge("a2", "a5");
        g.addEdge("a2", "a6");
        g.addEdge("a3", "a7");
        g.addEdge("a4", "a8");
        g.addEdge("a5", "a9");

        String target = "a8";

        if (!g.dfs("a0", target)) {
            System.out.println("Node tidak ditemukan");
        }
    }
}
