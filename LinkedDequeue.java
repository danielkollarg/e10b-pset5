/*
 * This class represented a Dequeue datatype implemented using a singly-linked
 * list with appropriate operations
 * 
 * @author Daniel Kollar-Gasiewski
 */
public class LinkedDequeue {

    private QueueNode tail;
    private QueueNode head;
    private int count;
    
    /*
     *  The QueueNode class is an inner class implemented to model a queue node;
     *  it can contain an Object type of data, and also holds the link to the
     *  next node in the queue.  If there are no other nodes, the link will be null.
     */
    class QueueNode {
        private Object item;
	    private QueueNode link;
    }

    /*
     * The DequeueUnderFlowException is an inner class implemented to model a
     * dequeue exception.
     */
    class DequeueUnderFlowException extends Exception {}

    /*
     * This constructor for the class will set up the needed instance variables
     * which begin with no nodes present and set to null.
     */
    public LinkedDequeue() {
        tail = head = null;
        count = 0;
    }

    /*
     * This method constructs a new QueueNode and adds it to the head of the
     * queue. If it is the first node in the dequeue the tail and head will
     * reference it, otherwise it is just added using the head variable. The
     * count is updated as well.
     * 
     * @param o The object to be added as part of a new QueueNode
     */
    public void headAdd(Object o) {
        QueueNode temp = new QueueNode();
	    temp.item = o;
	    temp.link = null;

        // if head is null, tail is also null
        if (head == null) {
            head = tail = temp;
        } else {
            // point new node to previous head
            temp.link = head;
            head = temp;
        }
	    count++;
    }

    /*
     * This method returns the object inside the QueueNode at the head of the
     * dequeue. If the dequeue is empty, it throws a DequeueUnderFlowException
     * exception.
     * 
     * @return Object The object that is at the head of the dequeue
     * @throws DequeueUnderFlowException
     */
    public Object headPeek() throws DequeueUnderFlowException {
        if (head == null) {
            throw new DequeueUnderFlowException();
        }
        return head.item;
    }

    /*
     * This method returns the object inside the QueueNode at the head of the 
     * dequeue and removes that object from the dequeue. If the dequeue is
     * empty, it throws a DequeueUnderFlowException exception.
     * 
     * @return Object The object that is at the head of the dequeue
     * @throws DequeueUnderFlowException
     */
    public Object headRemove() throws DequeueUnderFlowException {
        if (head == null) {
            throw new DequeueUnderFlowException();
        }
        Object temp = head.item;
        // head is next value
        head = head.link;
        if (head == null) {
            tail = null;
        }
        count--;
        return temp;
    }

    /*
     * This method constructs a new QueueNode and adds it to the tail of the
     * queue. If it is the first node in the dequeue the tail and head will
     * reference it, otherwise it is just added using the tail variable. The
     * count is updated as well.
     * 
     * @param o The object to be added as part of a new QueueNode
     */
    public void tailAdd(Object o) {
        QueueNode temp = new QueueNode();
	    temp.item = o;
	    temp.link = null;

        // if tail is null, head is also null
        if (tail == null) {
            head = tail = temp;
        } else {
            // point previous tail to new node
            tail.link = temp;
            tail = temp;
        }
	    count++;
    }

    /*
     * This method returns the object inside the QueueNode at the tail of the
     * dequeue. If the dequeue is empty, it throws a DequeueUnderFlowException
     * exception.
     * 
     * @return Object The object that is at the tail of the dequeue
     * @throws DequeueUnderFlowException
     */
    public Object tailPeek() throws DequeueUnderFlowException {
        if (tail == null) {
            throw new DequeueUnderFlowException();
        }
        return tail.item;
    }

    /*
     * This method returns the object inside the QueueNode at the tail of the 
     * dequeue and removes that object from the dequeue. If the dequeue is
     * empty, it throws a DequeueUnderFlowException exception.
     * 
     * @return Object The object that is at the tail of the dequeue
     * @throws DequeueUnderFlowException
     */
    public Object tailRemove() throws DequeueUnderFlowException {
        if (tail == null) {
            throw new DequeueUnderFlowException();
        }
        Object temp = tail.item;
        if (head == tail) {
            head = tail = null;
        } else {
            // locate tail - 1
            QueueNode node = head;
            while (node.link != tail) {
                node = node.link;
            }
            node.link = null;
            tail = node;        
        }
        count--;
        return temp;
    }

    /*
     * This method returns a boolean indicating if the dequeue is empty.
     * 
     * @return boolean The boolean indicating if the dequeue is empty
     */
    public boolean isEmpty() {
        if (head == null) {
            return true;
        }
        return false;
    }

    /*
     * This method returns an integer indicating the size of the dequeue (number
     * of nodes).
     * 
     * @return int The integer indicating the size of the dequeue
     */
    public int size() {
        return count;
    }

    /*
     * This method returns a String representing the dequeue. Each value in the
     * dequeue is on a new line.
     * 
     * @return String The string representing the dequeue
     */
    public String toString() {
        String result = "";
        QueueNode node = head;
        while (node != null) {
            result += node.item.toString() + "\n";
            node = node.link;
        }
        return result;
    }
}
