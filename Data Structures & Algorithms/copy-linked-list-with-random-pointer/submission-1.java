/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
        public Node copyRandomList(Node head) {
        Map<Node, Node> oldToCopy = new HashMap<>();
        Node oldCurrent = head;
        while (oldCurrent != null) {
            oldToCopy.put(oldCurrent, new Node(oldCurrent.val));
            oldCurrent = oldCurrent.next;
        }
        oldCurrent = head;
        while (oldCurrent != null) {
            Node newCurrent = oldToCopy.get(oldCurrent);
            newCurrent.next = oldToCopy.get(oldCurrent.next);
            newCurrent.random = oldToCopy.get(oldCurrent.random);
            oldCurrent = oldCurrent.next;
        }
        return oldToCopy.get(head);
    }
}
