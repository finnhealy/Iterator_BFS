import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashSet;
public class GraphIterator implements Iterator<Node> {
    Graph g;
    ArrayList<Node> stack = new ArrayList<>();
    private HashSet<Node> visited = new HashSet<>();

        public GraphIterator(Graph g) {
            this.g = g;
            stack.add(g.root);
        }

        public Node next(){
            Node n = stack.removeLast();
            visited.add(n);
            addSuccessors(n);
            return n;
        }

        public void addSuccessors(Node n){
            for (Node i : n.getSuccessors()){
                if (!visited.contains(i)){
                    stack.add(i);
                }
            }
        }

        public boolean hasNext(){
            return !(stack.size() == 0);
        }
    }

