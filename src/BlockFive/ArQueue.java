package BlockFive;

interface Queue {
    void enqueue(Object element);
    Object element();
    Object dequeue();
    int size();
    boolean isEmpty();
    void clear();
}

abstract class AbstractQueue implements Queue {
    protected int size = 0;

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    protected void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
    }
}

class LinkedQueue extends AbstractQueue {
    private static class Node {
        Object value;
        Node next;
        Node(Object value) {
            this.value = value;
        }
    }

    private Node head = null;
    private Node tail = null;

    @Override
    public void enqueue(Object element) {
        if (element == null) throw new IllegalArgumentException("Элемент не может быть null");
        Node newNode = new Node(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    @Override
    public Object element() {
        checkNotEmpty();
        return head.value;
    }

    @Override
    public Object dequeue() {
        checkNotEmpty();
        Object res = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return res;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
}

public class ArQueue {
    public static void main(String[] args) {
        System.out.println("Тест LinkedQueue");
        Queue linked = new LinkedQueue();
        linked.enqueue("A");
        linked.enqueue("B");
        linked.enqueue("C");
        System.out.println("Размер: " + linked.size());
        System.out.println("Первый: " + linked.element());
        System.out.println("Удален: " + linked.dequeue());
        System.out.println("Удален: " + linked.dequeue());
        System.out.println("Размер: " + linked.size());
        linked.clear();
        System.out.println("Пуста: " + linked.isEmpty());

        System.out.println("Тест ArrayQueue");
        ArrayQueue array = new ArrayQueue();
        array.enqueue(10);
        array.enqueue(20);
        System.out.println("Размер: " + array.size());
        System.out.println("Первый: " + array.element());
        System.out.println("Удален: " + array.dequeue());
        System.out.println("Пуста: " + array.isEmpty());
        array.clear();
        System.out.println("После clear пуста: " + array.isEmpty());
        
        System.out.println("Тест ArrayQueueModule");
        ArrayQueue.ArrayQueueModule.clear();
        ArrayQueue.ArrayQueueModule.enqueue("M1");
        System.out.println("Размер: " + ArrayQueue.ArrayQueueModule.size());
        System.out.println("Первый: " + ArrayQueue.ArrayQueueModule.element());

        System.out.println("Тест ArrayQueueADT");
        ArrayQueue.ArrayQueueADT adt = new ArrayQueue.ArrayQueueADT();
        ArrayQueue.ArrayQueueADT.enqueue(adt, "ADT1");
        System.out.println("Размер: " + ArrayQueue.ArrayQueueADT.size(adt));
        System.out.println("Первый: " + ArrayQueue.ArrayQueueADT.element(adt));
    }
}
