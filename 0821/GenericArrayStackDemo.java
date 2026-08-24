public class GenericArrayStackDemo {

    // Generic Stack
    static class ArrayStack<T> {

        private Object[] data;
        private int top;

        // 建立固定容量 Stack
        public ArrayStack(int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("容量必須大於 0");
            }

            data = new Object[capacity];
            top = 0;
        }

        // 放入資料
        public boolean push(T value) {
            if (isFull()) {
                System.out.println("Stack 已滿，無法 push：" + value);
                return false;
            }

            data[top] = value;
            top++;
            return true;
        }

        // 取出最上方資料
        @SuppressWarnings("unchecked")
        public T pop() {
            if (isEmpty()) {
                System.out.println("Stack 為空，無法 pop");
                return null;
            }

            top--;

            T value = (T) data[top];
            data[top] = null;

            return value;
        }

        // 查看最上方資料
        @SuppressWarnings("unchecked")
        public T peek() {
            if (isEmpty()) {
                System.out.println("Stack 為空，無法 peek");
                return null;
            }

            return (T) data[top - 1];
        }

        // 目前資料數量
        public int size() {
            return top;
        }

        // 是否為空
        public boolean isEmpty() {
            return top == 0;
        }

        // 是否已滿
        public boolean isFull() {
            return top == data.length;
        }
    }

    public static void main(String[] args) {

        // =========================
        // ArrayStack<String> 測試
        // =========================
        System.out.println("===== String Stack =====");

        ArrayStack<String> stringStack = new ArrayStack<>(3);

        stringStack.push("Apple");
        stringStack.push("Banana");
        stringStack.push("Orange");

        System.out.println("size = " + stringStack.size());
        System.out.println("peek = " + stringStack.peek());
        System.out.println("isEmpty = " + stringStack.isEmpty());
        System.out.println("isFull = " + stringStack.isFull());

        // Stack 已滿測試
        stringStack.push("Grape");

        System.out.println("pop = " + stringStack.pop());
        System.out.println("pop = " + stringStack.pop());
        System.out.println("pop = " + stringStack.pop());

        // 空 Stack 測試
        System.out.println("pop = " + stringStack.pop());

        // =========================
        // ArrayStack<Integer> 測試
        // =========================
        System.out.println();
        System.out.println("===== Integer Stack =====");

        ArrayStack<Integer> integerStack = new ArrayStack<>(4);

        integerStack.push(10);
        integerStack.push(20);
        integerStack.push(30);

        System.out.println("size = " + integerStack.size());
        System.out.println("peek = " + integerStack.peek());

        System.out.println("pop = " + integerStack.pop());
        System.out.println("pop = " + integerStack.pop());

        System.out.println("size = " + integerStack.size());
        System.out.println("isEmpty = " + integerStack.isEmpty());
        System.out.println("isFull = " + integerStack.isFull());
    }
}