public class NodePesanan {
    Pesanan22 data;
    NodePesanan prev, next;

    public NodePesanan(NodePesanan prev, Pesanan22 data, NodePesanan next) {
        this.prev = prev;
        this.data = data;
        this.next = next;
    }
}