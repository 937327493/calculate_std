public class 链表 {
    /**
     * 节点
     */
    public static class Node {

        private Node next;

        private int value;

        public Node() {

        }

        public Node(int value, Node next) {
            this.next = next;
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        public Node getNext() {
            return next;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(value);
            while (next != null) {
                stringBuilder.append(next.value);
                next = next.next;
            }

            return stringBuilder.toString();
        }
    }

    public static void main(String[] args) {
        Node node1, node2;
        node1 = new Node(9, new Node(8, new Node(7, null)));
        node2 = new Node(5, new Node(1, new Node(2, null)));

        Node node = substractNodeValue(node1, node2);

        System.out.println(node);
    }

    /**
     * 传入两个链表，返回一个差值链表
     */
    static Node substractNodeValue(Node first, Node second) {
        Node node3 = null, next = null;

        while (first != null && second != null) {
            if (next == null) {
                node3 = new Node(first.value - second.value, null);
                next = node3;
            } else {
                next.next = new Node(first.value - second.value, null);
                next = next.next;
            }
            first = first.next;
            second = second.next;
        }

        return node3;
    }
}
