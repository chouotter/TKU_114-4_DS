import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WebsiteLinkGraph {

    // 網頁 -> 它連出去的網頁
    private Map<String, Set<String>> graph;

    public WebsiteLinkGraph() {
        graph = new HashMap<>();
    }

    // 新增網頁
    public boolean addPage(String page) {

        if (graph.containsKey(page)) {
            return false;
        }

        graph.put(page, new HashSet<>());
        return true;
    }

    // 新增 directed link
    // from -> to
    public boolean addLink(String from, String to) {

        // 網頁不存在
        if (!graph.containsKey(from)
                || !graph.containsKey(to)) {
            return false;
        }

        // 不允許自己連自己
        if (from.equals(to)) {
            return false;
        }

        // Set 可避免重複 link
        return graph.get(from).add(to);
    }

    // 查詢 outgoing links
    public Set<String> getOutgoingLinks(String page) {

        if (!graph.containsKey(page)) {
            return new HashSet<>();
        }

        return new HashSet<>(graph.get(page));
    }

    // 計算 incoming count
    public int getIncomingCount(String page) {

        if (!graph.containsKey(page)) {
            return -1;
        }

        int count = 0;

        for (Set<String> links : graph.values()) {

            if (links.contains(page)) {
                count++;
            }
        }

        return count;
    }

    // 找出沒有 incoming link 的頁面
    public List<String> getNoIncomingPages() {

        List<String> result = new ArrayList<>();

        for (String page : graph.keySet()) {

            if (getIncomingCount(page) == 0) {
                result.add(page);
            }
        }

        return result;
    }

    // 找出沒有 outgoing link 的頁面
    public List<String> getNoOutgoingPages() {

        List<String> result = new ArrayList<>();

        for (Map.Entry<String, Set<String>> entry
                : graph.entrySet()) {

            if (entry.getValue().isEmpty()) {
                result.add(entry.getKey());
            }
        }

        return result;
    }

    // 輸出完整報告
    public void printReport() {

        System.out.println(
            "===== Website Link Report ====="
        );

        for (String page : graph.keySet()) {

            System.out.println("Page: " + page);

            System.out.println(
                "Outgoing: "
                + getOutgoingLinks(page)
            );

            System.out.println(
                "Incoming Count: "
                + getIncomingCount(page)
            );

            System.out.println();
        }

        System.out.println(
            "No Incoming Pages: "
            + getNoIncomingPages()
        );

        System.out.println(
            "No Outgoing Pages: "
            + getNoOutgoingPages()
        );
    }

    public static void main(String[] args) {

        WebsiteLinkGraph website =
            new WebsiteLinkGraph();

        // 新增網頁
        website.addPage("Home");
        website.addPage("Products");
        website.addPage("About");
        website.addPage("Contact");
        website.addPage("Help");
        website.addPage("Archive");

        // 建立網站連結
        website.addLink(
            "Home",
            "Products"
        );

        website.addLink(
            "Home",
            "About"
        );

        website.addLink(
            "Home",
            "Contact"
        );

        website.addLink(
            "Products",
            "Help"
        );

        website.addLink(
            "About",
            "Contact"
        );

        website.addLink(
            "Help",
            "Contact"
        );

        // 完整報告
        website.printReport();

        System.out.println();

        // 單獨測試
        System.out.println(
            "Home outgoing = "
            + website.getOutgoingLinks("Home")
        );

        System.out.println(
            "Contact incoming count = "
            + website.getIncomingCount("Contact")
        );

        System.out.println(
            "No incoming = "
            + website.getNoIncomingPages()
        );

        System.out.println(
            "No outgoing = "
            + website.getNoOutgoingPages()
        );

        System.out.println();

        // 測試重複 link
        boolean duplicate =
            website.addLink(
                "Home",
                "Products"
            );

        System.out.println(
            "Duplicate link added = "
            + duplicate
        );
    }
}