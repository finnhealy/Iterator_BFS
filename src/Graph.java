import java.util.Iterator;

public class Graph implements Iterable<Node> {
    Node root;
    Node end;
    public Graph(Node root) {
        this.root = root;
        this.end = root;
    }

    @Override
    public Iterator<Node> iterator(){
        return new GraphIterator(this);
    }

    public void addConnection(Node n1, Node n2) {
        n1.addNext(n2);

    }
}
