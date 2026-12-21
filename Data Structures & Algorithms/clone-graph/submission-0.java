/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> map = new HashMap<>();

    public Node cloneGraph(Node node) {
        // Base condition: empty graph
        if (node == null) {
            return null;
        }

        // Return existing clone if already visited
        if (map.containsKey(node)) {
            return map.get(node);
        }

        // Create a new node
        Node clone = new Node(node.val);

        // Store before exploring neighbours
        map.put(node, clone);

        // Recursively clone and connect neighbours
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }

        return clone;
    }
}