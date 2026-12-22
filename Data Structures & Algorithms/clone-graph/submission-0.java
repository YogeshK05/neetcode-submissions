class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        HashMap<Integer, Node> map = new HashMap<>();
        Queue<Node> q = new LinkedList<>();
        q.add(node);
        while (q.size() > 0) {
            int size = q.size();
            for (int s = 0; s < size; s++) {
                Node curr = q.remove();
                Node copy = map.computeIfAbsent(curr.val, k -> new Node());
                copy.val = curr.val;
                for (Node n: curr.neighbors) {
                    if (n == null) continue;
                    if (!map.containsKey(n.val)) q.add(n);
                    Node nbr = map.computeIfAbsent(n.val, k -> new Node());
                    copy.neighbors.add(nbr);
                }
            }
        }
        return map.get(1);
    }
}