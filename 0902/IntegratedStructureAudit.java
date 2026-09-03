public class IntegratedStructureAudit {

    public static void audit(
            int number,
            String scenario,
            String currentStructure,
            String recommendedStructure,
            String reason,
            String bigO) {

        boolean reasonable =
                currentStructure.equals(recommendedStructure);

        System.out.println("Case " + number);
        System.out.println("Scenario    : " + scenario);
        System.out.println("Current     : " + currentStructure);
        System.out.println("Recommended : " + recommendedStructure);
        System.out.println(
                "Reasonable  : " + reasonable
        );
        System.out.println("Reason      : " + reason);
        System.out.println("Main Big-O  : " + bigO);
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println(
                "Integrated Structure Audit"
        );
        System.out.println(
                "=========================="
        );
        System.out.println();

        audit(
                1,
                "Store items in sequence and access by index",
                "List",
                "List",
                "List is suitable for ordered data and index access.",
                "ArrayList get: O(1)"
        );

        audit(
                2,
                "Serve customers in arrival order",
                "List",
                "Queue",
                "Queue follows FIFO and directly represents waiting order.",
                "offer/poll: O(1)"
        );

        audit(
                3,
                "Maintain sorted student IDs and support search",
                "BST",
                "BST",
                "BST keeps keys ordered and supports efficient search when balanced.",
                "average search: O(log n)"
        );

        audit(
                4,
                "Always process the highest-priority task",
                "Queue",
                "Heap",
                "Heap efficiently provides the highest-priority item.",
                "insert/remove: O(log n), peek: O(1)"
        );

        audit(
                5,
                "Find a user directly by unique user ID",
                "Hash Table",
                "Hash Table",
                "Hash Table supports fast key-based lookup.",
                "average search: O(1)"
        );

        audit(
                6,
                "Represent roads connecting different cities",
                "Graph",
                "Graph",
                "Graph naturally represents vertices and connections.",
                "BFS/DFS: O(V + E)"
        );

        audit(
                7,
                "Find the shortest path in an unweighted network",
                "BST",
                "Graph",
                "The data contains relationships between vertices and BFS can find the shortest edge path.",
                "BFS: O(V + E)"
        );

        audit(
                8,
                "Process print jobs in first-in-first-out order",
                "Queue",
                "Queue",
                "Queue is designed for FIFO processing.",
                "offer/poll: O(1)"
        );

        audit(
                9,
                "Repeatedly retrieve the smallest value",
                "List",
                "Heap",
                "A min heap keeps the smallest value at the root.",
                "peek: O(1), remove: O(log n)"
        );

        audit(
                10,
                "Check whether a product ID already exists",
                "List",
                "Hash Table",
                "Hash-based lookup is faster than scanning a list for exact keys.",
                "average contains: O(1)"
        );

        audit(
                11,
                "Store a changing ordered collection",
                "List",
                "List",
                "List is suitable for maintaining a sequence of elements.",
                "append: amortized O(1)"
        );

        audit(
                12,
                "Determine whether two computers are connected through a network",
                "Graph",
                "Graph",
                "Network connectivity is naturally modeled as vertices and edges.",
                "BFS/DFS: O(V + E)"
        );
    }
}