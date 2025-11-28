public class Main {
    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);

        Graph g = new Graph(n1);
        g.addConnection(n1, n2);
        g.addConnection(n2, n3);
        g.addConnection(n2, n5);
        g.addConnection(n3, n4);



        for (Node i : g){
            System.out.println(i);
        }
    }
}