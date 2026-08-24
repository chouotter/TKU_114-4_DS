public class CircularQueuePractice {

    static class CircularQueue<T> {

        private Object[] data;
        private int front;
        private int rear;
        private int size;

        public CircularQueue(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("容量必須大於 0");
            }

            data = new Object[capacity];
            front = 0;
            rear = 0;
            size = 0;
        }

        // 加入資料
        public boolean enqueue(T value) {
            if (isFull()) {
                System.out.println("Queue 已滿，無法 enqueue: " + value);
                return false;
            }

            data[rear] = value;

            // rear 循環移動
            rear = (rear + 1) % data.length;

            size++;
            return true;
        }

        // 取出資料
        @SuppressWarnings("unchecked")
        public T dequeue() {
            if (isEmpty()) {
                System.out.println("Queue 為空，無法 dequeue");
                return null;
            }

            T value = (T) data[front];

            // 清除已取出的格子
            data[front] = null;

            // front 循環移動
            front = (front + 1) % data.length;

            size--;

            return value;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == data.length;
        }

        public int size() {
            return size;
        }

        // 顯示內部狀態
        public void printState() {
            System.out.print("array = [");

            for (int i = 0; i < data.length; i++) {
                System.out.print(data[i]);

                if (i < data.length - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
            System.out.println(
                "front = " + front
                + ", rear = " + rear
                + ", size = " + size
            );
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // 老師指定容量 4
        CircularQueue<String> queue = new CircularQueue<>(4);

        // 1. enqueue A
        System.out.println("操作：enqueue A");
        queue.enqueue("A");
        queue.printState();

        // 2. enqueue B
        System.out.println("操作：enqueue B");
        queue.enqueue("B");
        queue.printState();

        // 3. enqueue C
        System.out.println("操作：enqueue C");
        queue.enqueue("C");
        queue.printState();

        // 4. dequeue
        System.out.println("操作：dequeue");
        System.out.println("取出：" + queue.dequeue());
        queue.printState();

        // 5. dequeue
        System.out.println("操作：dequeue");
        System.out.println("取出：" + queue.dequeue());
        queue.printState();

        // 6. enqueue D
        System.out.println("操作：enqueue D");
        queue.enqueue("D");
        queue.printState();

        // 7. enqueue E
        System.out.println("操作：enqueue E");
        queue.enqueue("E");
        queue.printState();

        // 8. enqueue F
        System.out.println("操作：enqueue F");
        queue.enqueue("F");
        queue.printState();

        // 9. dequeue
        System.out.println("操作：dequeue");
        System.out.println("取出：" + queue.dequeue());
        queue.printState();

        // 10. enqueue G
        System.out.println("操作：enqueue G");
        queue.enqueue("G");
        queue.printState();

        // 最後依 FIFO 順序全部取出
        System.out.println("===== 最後依 FIFO 順序取出 =====");

        while (!queue.isEmpty()) {
            System.out.println("取出：" + queue.dequeue());
            queue.printState();
        }
    }
}