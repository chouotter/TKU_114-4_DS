public class DataStructureDecisionReport {

    public static void printDecision(
            int number,
            String requirement,
            String choice,
            String reason,
            String bigO) {

        System.out.println("Case " + number);
        System.out.println("Requirement : " + requirement);
        System.out.println("Choice      : " + choice);
        System.out.println("Reason      : " + reason);
        System.out.println("Main Big-O  : " + bigO);
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("Data Structure Decision Report");
        System.out.println("==============================");
        System.out.println();

        printDecision(
            1,
            "Access an element by index",
            "ArrayList",
            "Supports fast random access by index.",
            "get: O(1)"
        );

        printDecision(
            2,
            "Frequently insert or remove at both ends",
            "Deque",
            "Supports insertion and removal at both ends efficiently.",
            "add/remove first or last: O(1)"
        );

        printDecision(
            3,
            "Process customers in arrival order",
            "Queue",
            "Queue follows FIFO order.",
            "offer/poll: O(1)"
        );

        printDecision(
            4,
            "Implement undo operations",
            "Stack",
            "Stack follows LIFO order, so the latest operation is undone first.",
            "push/pop: O(1)"
        );

        printDecision(
            5,
            "Store unique student IDs",
            "HashSet",
            "HashSet prevents duplicate values and provides fast lookup.",
            "add/contains: average O(1)"
        );

        printDecision(
            6,
            "Find student information by student ID",
            "HashMap",
            "HashMap stores key-value pairs and supports fast lookup by key.",
            "put/get: average O(1)"
        );

        printDecision(
            7,
            "Always process the highest-priority task first",
            "PriorityQueue",
            "PriorityQueue efficiently retrieves the highest or lowest priority item.",
            "offer/poll: O(log n), peek: O(1)"
        );

        printDecision(
            8,
            "Keep data sorted and support ordered search",
            "TreeSet",
            "TreeSet keeps elements sorted automatically.",
            "add/remove/contains: O(log n)"
        );

        printDecision(
            9,
            "Search efficiently in already sorted array data",
            "Binary Search",
            "Binary search repeatedly halves the search range.",
            "search: O(log n)"
        );

        printDecision(
            10,
            "Find the shortest path in an unweighted graph",
            "BFS + Queue",
            "BFS explores vertices layer by layer and finds the minimum edge path.",
            "O(V + E)"
        );

        printDecision(
            11,
            "Explore a graph deeply without recursion",
            "Iterative DFS + Stack",
            "A stack can simulate recursive DFS and explore one path deeply first.",
            "O(V + E)"
        );

        printDecision(
            12,
            "Represent connections between vertices efficiently",
            "Adjacency List",
            "Stores only existing edges and is efficient for sparse graphs.",
            "Space: O(V + E)"
        );
    }
}