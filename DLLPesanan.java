public class DLLPesanan {
    NodePesanan head, tail;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahPesanan(Pesanan22 p) {
        NodePesanan newNode = new NodePesanan(null, p, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void sortingNamaPesanan() {
        if (head == null) {
            return;
        }

        for (NodePesanan i = head; i.next != null; i = i.next) {
            for (NodePesanan j = i.next; j != null; j = j.next) {

                if (i.data.namaPesanan.compareToIgnoreCase(
                        j.data.namaPesanan) > 0) {

                    Pesanan22 temp = i.data;
                    i.data = j.data;
                    j.data = temp;
                }
            }
        }
    }

    public void tampilPesanan() {
        if (isEmpty()) {
            System.out.println("Belum ada pesanan");
            return;
        }

        sortingNamaPesanan();

        int total = 0;

        System.out.println("\nLAPORAN PESANAN");
        System.out.println("=================================================");
        System.out.printf("%-15s %-20s %-10s\n",
                "Kode", "Nama Pesanan", "Harga");

        NodePesanan current = head;

        while (current != null) {
            System.out.printf("%-15d %-20s %-10d\n",
                    current.data.kodePesanan,
                    current.data.namaPesanan,
                    current.data.harga);

            total += current.data.harga;

            current = current.next;
        }

        System.out.println("=================================================");
        System.out.println("Total Pendapatan : " + total);
    }
}