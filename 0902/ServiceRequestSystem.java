import java.util.*;

public class ServiceRequestSystem {

    static class ServiceRequest {
        String id;
        String description;
        int priority;
        long sequence;

        public ServiceRequest(
                String id,
                String description,
                int priority,
                long sequence) {

            this.id = id;
            this.description = description;
            this.priority = priority;
            this.sequence = sequence;
        }

        @Override
        public String toString() {
            return "ServiceRequest{" +
                    "id='" + id + '\'' +
                    ", description='" + description + '\'' +
                    ", priority=" + priority +
                    '}';
        }
    }

    private Map<String, ServiceRequest> requestMap;

    private PriorityQueue<ServiceRequest> requestQueue;

    private long nextSequence;

    public ServiceRequestSystem() {

        requestMap = new HashMap<>();

        requestQueue = new PriorityQueue<>(
            (a, b) -> {
                if (a.priority != b.priority) {
                    return Integer.compare(
                        b.priority,
                        a.priority
                    );
                }

                return Long.compare(
                    a.sequence,
                    b.sequence
                );
            }
        );

        nextSequence = 0;
    }

    public boolean addRequest(
            String id,
            String description,
            int priority) {

        if (requestMap.containsKey(id)) {
            System.out.println(
                "Add failed: duplicate id " + id
            );
            return false;
        }

        ServiceRequest request =
                new ServiceRequest(
                    id,
                    description,
                    priority,
                    nextSequence++
                );

        requestMap.put(id, request);
        requestQueue.offer(request);

        System.out.println(
            "Added: " + request
        );

        return true;
    }

    public ServiceRequest findRequest(String id) {

        return requestMap.get(id);
    }

    public ServiceRequest peekNextRequest() {

        return requestQueue.peek();
    }

    public ServiceRequest processNextRequest() {

        if (requestQueue.isEmpty()) {
            return null;
        }

        ServiceRequest request =
                requestQueue.poll();

        requestMap.remove(request.id);

        return request;
    }

    public boolean cancelRequest(String id) {

        ServiceRequest request =
                requestMap.get(id);

        if (request == null) {
            System.out.println(
                "Cancel failed: " + id + " not found."
            );
            return false;
        }

        requestMap.remove(id);
        requestQueue.remove(request);

        System.out.println(
            "Cancelled: " + request
        );

        return true;
    }

    public int size() {
        return requestMap.size();
    }

    public void printStatus() {

        System.out.println();
        System.out.println("=== System Status ===");

        System.out.println(
            "Request count = " + size()
        );

        System.out.println(
            "Map IDs = " + requestMap.keySet()
        );

        List<ServiceRequest> temp =
                new ArrayList<>(requestQueue);

        temp.sort(requestQueue.comparator());

        System.out.println("Priority Queue:");

        for (ServiceRequest request : temp) {
            System.out.println(request);
        }

        System.out.println();
    }

    public static void main(String[] args) {

        ServiceRequestSystem system =
                new ServiceRequestSystem();

        system.addRequest(
            "R001",
            "Reset password",
            2
        );

        system.addRequest(
            "R002",
            "Server unavailable",
            5
        );

        system.addRequest(
            "R003",
            "Printer problem",
            1
        );

        system.addRequest(
            "R004",
            "Network failure",
            5
        );

        system.printStatus();

        System.out.println(
            "Find R003 = "
            + system.findRequest("R003")
        );

        System.out.println(
            "Next request = "
            + system.peekNextRequest()
        );

        System.out.println();

        system.cancelRequest("R002");

        system.printStatus();

        ServiceRequest processed =
                system.processNextRequest();

        System.out.println(
            "Processed = " + processed
        );

        system.printStatus();

        system.cancelRequest("R999");
    }
}