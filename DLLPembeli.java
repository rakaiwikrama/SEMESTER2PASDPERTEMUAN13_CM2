public class DLLPembeli {
    NodePembeli head, tail;
    int nomor = 1;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahAntrian(String nama, String hp) {
        Pembeli22 p = new Pembeli22(nomor++, nama, hp);
        NodePembeli newNode = new NodePembeli(null, p, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        System.out.println("Antrian berhasil ditambahkan dengan nomor: "
                + p.noAntrian);
    }

    public void cetakAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }

        System.out.println("========================================");
        System.out.println("\nDaftar Antrian Pembeli");
        System.out.println("========================================");
        System.out.printf("%-15s %-15s %-15s\n",
                "No Antrian", "Nama", "No HP");

        NodePembeli current = head;

        while (current != null) {
            System.out.printf("%-15d %-15s %-15s\n",
                    current.data.noAntrian,
                    current.data.namaPembeli,
                    current.data.noHp);

            current = current.next;
        }
    }

    public Pembeli22 hapusAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return null;
        }

        Pembeli22 data = head.data;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        return data;
    }
}