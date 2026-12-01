package BlockFive;

public class ArrayQueue {
    public static class ArrayQueueModule {
        private static final int DEFAULT_CAPACITY = 10;
        private static Object[] elements = new Object[DEFAULT_CAPACITY];
        private static int head = 0;
        private static int tail = 0;
        private static int size = 0;
        public static void enqueue(Object element) {
            if (element == null) throw new IllegalArgumentException("Элемент не может быть null");
            ensureCapacity(size + 1);
            elements[tail] = element;
            tail = (tail + 1) % elements.length;
            size++;
        }
        public static Object element() {
            if (size == 0) throw new IllegalStateException("Очередь пуста");
            return elements[head];
        }
        public static Object dequeue() {
            if (size == 0) throw new IllegalStateException("Очередь пуста");
            Object res = elements[head];
            elements[head] = null;
            head = (head + 1) % elements.length;
            size--;
            return res;
        }
        public static int size() {
            return size;
        }
        public static boolean isEmpty() {
            return size == 0;
        }
        public static void clear() {
            elements = new Object[DEFAULT_CAPACITY];
            head = 0;
            tail = 0;
            size = 0;
        }
        private static void ensureCapacity(int capacity) {
            if (capacity > elements.length) {
                Object[] newElements = new Object[elements.length * 2];
                for (int i = 0; i < size; i++) {
                    newElements[i] = elements[(head + i) % elements.length];
                }
                elements = newElements;
                head = 0;
                tail = size;
            }
        }
    }
    public static class ArrayQueueADT {
        private int head = 0;
        private int tail = 0;
        private int size = 0;
        private Object[] elements = new Object[10];
        public static void enqueue(ArrayQueueADT queue, Object element) {
            if (queue == null || element == null) throw new IllegalArgumentException();
            ensureCapacity(queue, queue.size + 1);
            queue.elements[queue.tail] = element;
            queue.tail = (queue.tail + 1) % queue.elements.length;
            queue.size++;
        }
        public static Object element(ArrayQueueADT queue) {
            if (queue == null || queue.size == 0) throw new IllegalStateException();
            return queue.elements[queue.head];
        }
        public static Object dequeue(ArrayQueueADT queue) {
            if (queue == null || queue.size == 0) throw new IllegalStateException();
            Object res = queue.elements[queue.head];
            queue.elements[queue.head] = null;
            queue.head = (queue.head + 1) % queue.elements.length;
            queue.size--;
            return res;
        }
        public static int size(ArrayQueueADT queue) {
            if (queue == null) throw new IllegalArgumentException();
            return queue.size;
        }
        public static boolean isEmpty(ArrayQueueADT queue) {
            if (queue == null) throw new IllegalArgumentException();
            return queue.size == 0;
        }
        public static void clear(ArrayQueueADT queue) {
            if (queue == null) throw new IllegalArgumentException();
            queue.elements = new Object[10];
            queue.head = 0;
            queue.tail = 0;
            queue.size = 0;
        }
        private static void ensureCapacity(ArrayQueueADT queue, int capacity) {
            if (capacity > queue.elements.length) {
                Object[] newElements = new Object[queue.elements.length * 2];
                for (int i = 0; i < queue.size; i++) {
                    newElements[i] = queue.elements[(queue.head + i) % queue.elements.length];
                }
                queue.elements = newElements;
                queue.head = 0;
                queue.tail = queue.size;
            }
        }
    }
    private int head = 0;
    private int tail = 0;
    private int size = 0;
    private Object[] elements = new Object[10];
    public void enqueue(Object element) {
        if (element == null) throw new IllegalArgumentException();
        ensureCapacity(size + 1);
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
        size++;
    }
    public Object element() {
        if (size == 0) throw new IllegalStateException();
        return elements[head];
    }
    public Object dequeue() {
        if (size == 0) throw new IllegalStateException();
        Object res = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return res;
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public void clear() {
        elements = new Object[10];
        head = 0;
        tail = 0;
        size = 0;
    }
    private void ensureCapacity(int capacity) {
        if (capacity > elements.length) {
            Object[] newElements = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[(head + i) % elements.length];
            }
            elements = newElements;
            head = 0;
            tail = size;
        }
    }
    public static void main(String[] args) {
        System.out.println("Тест 1: ArrayQueueModule");
        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue("A");
        ArrayQueueModule.enqueue("B");
        System.out.println("Размер (2): " + ArrayQueueModule.size());
        System.out.println("Первый (A): " + ArrayQueueModule.element());
        System.out.println("Удален (A): " + ArrayQueueModule.dequeue());
        System.out.println("Пуста (false): " + ArrayQueueModule.isEmpty());
        ArrayQueueModule.clear();
        System.out.println("После clear (true): " + ArrayQueueModule.isEmpty());
        System.out.println("Тест 2: ArrayQueueADT");
        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueADT.enqueue(adt, 10);
        ArrayQueueADT.enqueue(adt, 20);
        System.out.println("Размер (2): " + ArrayQueueADT.size(adt));
        System.out.println("Первый (10): " + ArrayQueueADT.element(adt));
        System.out.println("Удален (10): " + ArrayQueueADT.dequeue(adt));
        System.out.println("Пуста (false): " + ArrayQueueADT.isEmpty(adt));
        ArrayQueueADT.clear(adt);
        System.out.println("После clear (true): " + ArrayQueueADT.isEmpty(adt));
        System.out.println("Тест 3: ArrayQueue");
        ArrayQueue q = new ArrayQueue();
        q.enqueue(1.5);
        q.enqueue(2.5);
        System.out.println("Размер (2): " + q.size());
        System.out.println("Первый (1.5): " + q.element());
        System.out.println("Удален (1.5): " + q.dequeue());
        System.out.println("Пуста (false): " + q.isEmpty());
        q.clear();
        System.out.println("После clear (true): " + q.isEmpty());
        System.out.println("Тест 4: Цикличность (заворот)");
        ArrayQueue q2 = new ArrayQueue();
        q2.enqueue(1);
        q2.enqueue(2);
        q2.dequeue(); 
        q2.enqueue(3); 
        q2.enqueue(4);
        System.out.println("Размер (3): " + q2.size());
        System.out.println("Удален (2): " + q2.dequeue());
        System.out.println("Удален (3): " + q2.dequeue());
        System.out.println("Удален (4): " + q2.dequeue());
    }
}