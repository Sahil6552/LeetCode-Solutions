/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if(head==null) return head;
        Node temp = head;
        while(temp!=null){
            if(temp.child==null) temp = temp.next;
            else{
                Node curr = temp;
                Node fwd = temp.next;
                Node c = flatten(temp.child);
                temp.child=null;
                Node ok = c;
                curr.next = ok;
                ok.prev = curr;
                while(ok.next!=null){
                    ok = ok.next;
                }
                ok.next = fwd;
                if(fwd!=null)  fwd.prev = ok; 
            }
        }
        return head;
    }
}