import java.util.ArrayList;

public class Node {
    private int value;
    private ArrayList<Node> next = new ArrayList<>();

    public Node(int value) {
        this.value = value;
    }


    public ArrayList<Node> getSuccessors(){
        return next;
    }




    public void addNext(Node n){
        next.add(n);
    }

    @Override
    public String toString() {
        return Integer.toString(value);
    }
}
