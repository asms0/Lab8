/**
 * Implements a generic queue.
 * 
 * @author (names)
 * @version (date)
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }

    public boolean isEmpty()
    {
        return head == null;
    }

    public void enqueue(E element)
    {
        Node<E> newNode = new Node<E>(element,null);
        if (isEmpty()){
            head = newNode;
            tail = newNode;
        } else{
            newNode.previous=tail;
            tail.next = newNode;
            tail =newNode;

        }
    }

    public E dequeue()
    {
        if (isEmpty()){
            return null;
        }
        E frontData = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }else {
            head.previous = null;
        }
        return frontData;
    }

    public E getFront()
    {
        if(isEmpty()){
            return null;
        }
        return head.value;

    }

    public void clear()
    {
        head = null;
        tail = null;
    }

    public String toString()
    {
        if (isEmpty()){
            return "";

        }

        StringBuilder strung = new StringBuilder();
        Node<E> current = head;
        while(current != null){
            strung.append(current.value);
            if(current.next != null){
                strung.append(" ");
            }
            current = current.next;
        }
        return strung.toString();
    }
}