import java.util.NoSuchElementException;

/**
 * Implements a generic stack.  
 * 
 * @author (names)
 * @version (date)
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    public  void push (E element)
    {
        Node <E> temp = new Node(element,head);
        head = temp;

    }

    public E pop ()
    {
        if(head == null){
            return null;
        }
        E removedData = head.value;
        head = head.next;
        return removedData;
    }

    public E peek()
    {
        if (head == null){
            return null;
        }
        return head.value; 

    }

    public boolean isEmpty(){
        return head == null;

    }

    public void clear(){
        head = null; 
    }

    public int search(Object obj)
    {
        Node<E> current = head;
        int position = 1;
        while(current != null){
            if(obj == null){
                if(current.value == null) {
                    return position; 
                }
            } else if(obj.equals(current.value)){
                return position;
            }
            current = current.next;
            position++;
        }
        return -1; 
    }

    public String toString(){
        if (head == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        Node<E> current = head;
        while (current != null){
            sb.append(current.value);
            if(current.next != null){
                sb.append(" ");   
            }
            current = current.next;

        }
        return sb.toString();
    }
}


