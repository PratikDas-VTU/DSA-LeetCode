class MyLinkedList {

    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }

        Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

    Node head;
    Node tail;
    int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // Return node at index (helper method)
    private Node getNode(int index) {
        Node node = head;

        for (int i = 0; i < index; i++) {
            node = node.next;
        }

        return node;
    }

    // Return value at index
    public int get(int index) {

        if (index < 0 || index >= size) {
            return -1;
        }

        return getNode(index).val;
    }

    public void addAtHead(int val) {

        Node newNode = new Node(val);

        newNode.next = head;
        head = newNode;

        if (tail == null) {
            tail = newNode;
        }

        size++;
    }

    public void addAtTail(int val) {

        if (tail == null) {
            addAtHead(val);
            return;
        }

        Node node = new Node(val);

        tail.next = node;
        tail = node;

        size++;
    }

    public void addAtIndex(int index, int val) {

        if (index < 0 || index > size) {
            return;
        }

        if (index == 0) {
            addAtHead(val);
            return;
        }

        if (index == size) {
            addAtTail(val);
            return;
        }

        Node temp = getNode(index - 1);

        Node node = new Node(val, temp.next);
        temp.next = node;

        size++;
    }

    public void deleteAtIndex(int index) {

        if (index < 0 || index >= size) {
            return;
        }

        if (index == 0) {
            deleteFirst();
            return;
        }

        if (index == size - 1) {
            deleteLast();
            return;
        }

        Node prev = getNode(index - 1);

        prev.next = prev.next.next;

        size--;
    }

    private void deleteFirst() {

        if (head == null) {
            return;
        }

        head = head.next;

        if (head == null) {
            tail = null;
        }

        size--;
    }

    private void deleteLast() {

        if (size <= 1) {
            deleteFirst();
            return;
        }

        Node secondLast = getNode(size - 2);

        tail = secondLast;
        tail.next = null;

        size--;
    }
}
