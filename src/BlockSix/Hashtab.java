package BlockSix;
import java.util.TreeSet;

public class Hashtab<K,V> {
    private K[] keys;
    private V[] values;
    private int capacity;
    private int size;

    private static final Object DELETED = new Object();
        public Hashtab(int capacity) {
        hashtabInit(capacity);
    }

    private int hashtabHash(K key) {
        if (key == null) throw new IllegalArgumentException("key is null");
        return (key.hashCode() & 0x7fffffff) % capacity;
    }

    @SuppressWarnings("unchecked")
    public void hashtabInit(int capacity){
        this.keys = (K[]) new Object[capacity];
        this.values = (V[]) new Object[capacity];
        this.capacity = capacity;
        this.size = 0;
    }

    public void hashtabAdd(K key, V value){
        int idx = hashtabHash(key);
        int firstDeleted = -1;

        for(int i = 0; i < capacity; i++){
           int pos = (idx + i) % capacity;

            if (keys[pos] == null) {
                int target = (firstDeleted != -1) ? firstDeleted : pos;
                keys[target] = key;
                values[target] = value;
                size++;
                return;
            }
            if (keys[pos] == DELETED) {
                if (firstDeleted == -1) firstDeleted = pos;
                continue;
            }
            if (keys[pos].equals(key)) {
                values[pos] = value;
                return;
            }
        }

        if (firstDeleted != -1) {
            keys[firstDeleted] = key;
            values[firstDeleted] = value;
            size++;
            return;
        }

        throw new RuntimeException("Hash table is full");
    }

    public V hashtabLookup(K key) {
        int idx = hashtabHash(key);

        for (int i = 0; i < capacity; i++) {
            int pos = (idx + i) % capacity;

            if (keys[pos] == null) return null;
            if (keys[pos] != DELETED && keys[pos].equals(key)) {
                return values[pos];
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    public V hashtabDelete(K key) {
        int idx = hashtabHash(key);

        for (int i = 0; i < capacity; i++) {
            int pos = (idx + i) % capacity;

            if (keys[pos] == null) return null;
            if (keys[pos] != DELETED && keys[pos].equals(key)) {
                V old = values[pos];
                keys[pos] = (K) DELETED;
                values[pos] = (V) DELETED;
                size--;
                return old;
            }
        }
        return null;
    }
    public static void main(String[] args){
    System.out.println("Словарь элементов");
        Hashtab<String, Integer> dictionary = new Hashtab<>(20);

        dictionary.hashtabAdd("John Smith", 5211234);
        dictionary.hashtabAdd("Lisa Smith", 5218976);
        dictionary.hashtabAdd("Sam Doe", 5215030);
        dictionary.hashtabAdd("Sandra Dee", 5219655);
        dictionary.hashtabAdd("Ted Baker", 4184165);
        dictionary.hashtabAdd("Alice Brown", 1112223);
        dictionary.hashtabAdd("Bob White", 4445556);
        dictionary.hashtabAdd("Charlie Green", 7778889);
        dictionary.hashtabAdd("David Black", 1234567);
        dictionary.hashtabAdd("Eve Grey", 9876543);
        dictionary.hashtabAdd("Eva Grey", 96544256);
        dictionary.hashtabAdd("Conia White", 11111111);
        
        System.out.println("Словарь создан и заполнен "+dictionary.size+" элементами.");

        System.out.println("3: Поиск и удаление");
        System.out.println("1. Поиск 'Sandra Dee': " + dictionary.hashtabLookup("Sandra Dee"));
        System.out.println("2. Удаляем 'Sandra Dee'... Удаленное значение: " + dictionary.hashtabDelete("Sandra Dee"));
        System.out.println("3. Поиск 'Sandra Dee' после удаления: " + dictionary.hashtabLookup("Sandra Dee"));
        System.out.println("4. Проверка, что 'Ted Baker' не удалился: " + dictionary.hashtabLookup("Ted Baker"));

        
        System.out.println("4: Set с приоритетом");
        TreeSet<Integer> priorityQueue = new TreeSet<>();
        priorityQueue.add(50);
        priorityQueue.add(5);
        priorityQueue.add(24);
        priorityQueue.add(10);
        priorityQueue.add(90);
        priorityQueue.add(30);
        priorityQueue.add(70);
        priorityQueue.add(20);
        priorityQueue.add(80);
        priorityQueue.add(40);
        priorityQueue.add(60);
        priorityQueue.add(100);
        
        System.out.println("Элементы в Set: " + priorityQueue);
        System.out.println("Извлечение элементов (с наивысшим приоритетом, т.е. наименьших):");
        
        // Извлекаем 3 элемента
        System.out.println("Извлечен: " + priorityQueue.pollFirst());
        System.out.println("Извлечен: " + priorityQueue.pollFirst());
        System.out.println("Извлечен: " + priorityQueue.pollFirst());
        
        System.out.println("Оставшиеся элементы: " + priorityQueue);
    }
}


