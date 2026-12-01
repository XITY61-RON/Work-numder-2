package BlockSix;

public class HeshTables {

    static class HashTable {
        private final Double[] keys;
        private final String[] values;
        private final int size;
        private final boolean[] used;
        public HashTable(int size) {
            this.size = size;
            keys = new Double[size];
            values = new String[size];
            used = new boolean[size];
        }
        private int hash(double key) {
            return (int) (Math.abs(key * 2654435761L) % size);
        }
        public void put(double key, String value) {
            int index = hash(key);
            int start = index;
            do {
                if (!used[index] || keys[index].equals(key)) {
                    keys[index] = key;
                    values[index] = value;
                    used[index] = true;
                    return;
                }
                index = (index + 1) % size;
            } while (index != start);
            throw new RuntimeException("Таблица заполнена");
        }
        public String get(double key) {
            int index = hash(key);
            int start = index;
            do {
                if (!used[index]) return null;
                if (keys[index].equals(key)) return values[index];
                index = (index + 1) % size;
            } while (index != start);
            return null;
        }
        public void remove(double key) {
            int index = hash(key);
            int start = index;
            do {
                if (!used[index]) return;
                if (keys[index].equals(key)) {
                    used[index] = false;
                    keys[index] = null;
                    values[index] = null;
                    return;
                }
                index = (index + 1) % size;
            } while (index != start);
        }
    }
    public static void main(String[] args) {
        HashTable table = new HashTable(10);
        table.put(1.5, "One and half");
        table.put(2.7, "Two point seven");
        table.put(3.14, "Pi");
        table.put(1.5, "Updated one and half");
        System.out.println("1.5 -> " + table.get(1.5));
        System.out.println("2.7 -> " + table.get(2.7));
        System.out.println("3.14 -> " + table.get(3.14));
        System.out.println("99.9 -> " + table.get(99.9));

        table.remove(2.7);
        System.out.println("После удаления 2.7 -> " + table.get(2.7));
    }
}
