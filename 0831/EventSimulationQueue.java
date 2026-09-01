import java.util.PriorityQueue;

public class EventSimulationQueue {

    static class Event {
        int time;
        String type;
        long sequence;
        boolean cancelled;

        public Event(int time, String type, long sequence) {
            this.time = time;
            this.type = type;
            this.sequence = sequence;
            this.cancelled = false;
        }

        @Override
        public String toString() {
            return "Event{" +
                    "time=" + time +
                    ", type='" + type + '\'' +
                    ", sequence=" + sequence +
                    '}';
        }
    }

    private PriorityQueue<Event> queue;
    private long nextSequence;

    public EventSimulationQueue() {
        nextSequence = 0;

        queue = new PriorityQueue<>((a, b) -> {
            // 1. 時間越早越優先
            if (a.time != b.time) {
                return Integer.compare(a.time, b.time);
            }

            // 2. 時間相同時，sequence 越小越優先
            return Long.compare(a.sequence, b.sequence);
        });
    }

    // 新增事件
    public Event addEvent(int time, String type) {
        Event event = new Event(
                time,
                type,
                nextSequence++
        );

        queue.offer(event);

        System.out.println("新增事件：" + event);

        return event;
    }

    // 取消指定事件
    public boolean cancelEvent(Event event) {
        if (event == null || event.cancelled) {
            return false;
        }

        event.cancelled = true;

        System.out.println("取消事件：" + event);

        return true;
    }

    // 執行所有事件
    public void run() {
        System.out.println();
        System.out.println("=== 開始事件模擬 ===");

        while (!queue.isEmpty()) {
            Event event = queue.poll();

            if (event.cancelled) {
                System.out.println(
                        "跳過已取消事件：" + event
                );
                continue;
            }

            System.out.println(
                    "執行事件：" + event
            );
        }

        System.out.println("=== 模擬結束 ===");
    }

    // 目前尚未取出的事件數量
    public int size() {
        return queue.size();
    }

    public static void main(String[] args) {

        EventSimulationQueue simulator =
                new EventSimulationQueue();

        System.out.println("=== 建立事件 ===");

        Event e1 = simulator.addEvent(10, "LOGIN");
        Event e2 = simulator.addEvent(5, "MESSAGE");
        Event e3 = simulator.addEvent(10, "SAVE");
        Event e4 = simulator.addEvent(3, "START");
        Event e5 = simulator.addEvent(5, "NOTIFICATION");
        Event e6 = simulator.addEvent(20, "LOGOUT");

        System.out.println();
        System.out.println(
                "目前事件數量：" + simulator.size()
        );

        System.out.println();
        System.out.println("=== 取消事件 ===");

        simulator.cancelEvent(e3);

        simulator.run();
    }
}