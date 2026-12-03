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
    public Node cloneGraph(Node node) {
        if(node == null){
            return null;
        }
        Map<Node,Node> map = new HashMap<>();
        Queue<Node> q = new LinkedList<>();
        q.offer(node);
        map.put(node,new Node(node.val));
        while(!q.isEmpty()){
            Node curr = q.poll();
            Node nextmap = map.get(curr);
            for(Node next : curr.neighbors){
                if(!map.containsKey(next)){
                    map.put(next,new Node(next.val));
                    q.offer(next);
                }
                nextmap.neighbors.add(map.get(next));
            }
        }
        return map.get(node);
        
    }
}