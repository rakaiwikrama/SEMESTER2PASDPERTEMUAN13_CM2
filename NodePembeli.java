public class NodePembeli {
    Pembeli22 data;
    NodePembeli prev, next;

    public NodePembeli(NodePembeli prev, Pembeli22 data, NodePembeli next) {
        this.prev = prev;
        this.data = data;
        this.next = next;
    }
}
