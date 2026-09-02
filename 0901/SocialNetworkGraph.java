import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SocialNetworkGraph {

    private Map<String, Set<String>> graph;

    public SocialNetworkGraph() {
        graph = new HashMap<>();
    }

    // 新增使用者
    public boolean addUser(String user) {

        if (graph.containsKey(user)) {
            return false;
        }

        graph.put(user, new HashSet<>());
        return true;
    }

    // 建立好友關係
    public boolean addFriendship(String first, String second) {

        // 使用者不存在
        if (!graph.containsKey(first)
                || !graph.containsKey(second)) {
            return false;
        }

        // 不能加自己為好友
        if (first.equals(second)) {
            return false;
        }

        // 已經是好友
        if (graph.get(first).contains(second)) {
            return false;
        }

        graph.get(first).add(second);
        graph.get(second).add(first);

        return true;
    }

    // 解除好友
    public boolean removeFriendship(String first, String second) {

        if (!graph.containsKey(first)
                || !graph.containsKey(second)) {
            return false;
        }

        if (!graph.get(first).contains(second)) {
            return false;
        }

        graph.get(first).remove(second);
        graph.get(second).remove(first);

        return true;
    }

    // 查詢某位使用者的好友
    public Set<String> getFriends(String user) {

        if (!graph.containsKey(user)) {
            return new HashSet<>();
        }

        return new HashSet<>(graph.get(user));
    }

    // 查詢共同好友
    public Set<String> mutualFriends(
            String first,
            String second) {

        Set<String> result = new HashSet<>();

        if (!graph.containsKey(first)
                || !graph.containsKey(second)) {
            return result;
        }

        result.addAll(graph.get(first));

        // 只保留 second 也有的好友
        result.retainAll(graph.get(second));

        return result;
    }

    // 查詢孤立使用者
    public List<String> isolatedUsers() {

        List<String> result = new ArrayList<>();

        for (Map.Entry<String, Set<String>> entry
                : graph.entrySet()) {

            if (entry.getValue().isEmpty()) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

    // 印出整個社群
    public void printGraph() {

        System.out.println("===== Social Network =====");

        for (Map.Entry<String, Set<String>> entry
                : graph.entrySet()) {

            System.out.println(
                entry.getKey() + " -> " + entry.getValue()
            );
        }
    }

    public static void main(String[] args) {

        SocialNetworkGraph network =
            new SocialNetworkGraph();

        // 新增使用者
        network.addUser("Alice");
        network.addUser("Bob");
        network.addUser("Charlie");
        network.addUser("David");
        network.addUser("Emma");

        // 建立好友關係
        network.addFriendship("Alice", "Bob");
        network.addFriendship("Alice", "Charlie");
        network.addFriendship("Bob", "Charlie");
        network.addFriendship("Bob", "David");

        network.printGraph();

        System.out.println();

        System.out.println(
            "Alice friends = "
            + network.getFriends("Alice")
        );

        System.out.println(
            "Bob friends = "
            + network.getFriends("Bob")
        );

        System.out.println();

        System.out.println(
            "Alice & Bob mutual friends = "
            + network.mutualFriends("Alice", "Bob")
        );

        System.out.println();

        System.out.println(
            "Isolated users = "
            + network.isolatedUsers()
        );

        System.out.println();

        // 測試解除好友
        System.out.println("=== Remove Friendship ===");

        network.removeFriendship("Bob", "David");

        System.out.println(
            "Bob friends = "
            + network.getFriends("Bob")
        );

        System.out.println(
            "David friends = "
            + network.getFriends("David")
        );

        System.out.println(
            "Isolated users = "
            + network.isolatedUsers()
        );
    }
}