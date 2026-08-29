public class MemberBstIndex {

    // =====================================
    // Member
    // =====================================
    static class Member {
        String memberId;
        String name;
        String email;

        Member(String memberId, String name, String email) {
            this.memberId = memberId;
            this.name = name;
            this.email = email;
        }

        @Override
        public String toString() {
            return "Member{" +
                    "id='" + memberId + '\'' +
                    ", name='" + name + '\'' +
                    ", email='" + email + '\'' +
                    '}';
        }
    }

    // =====================================
    // Node
    // Node 保存 Member object
    // =====================================
    static class Node {
        Member member;
        Node left;
        Node right;

        Node(Member member) {
            this.member = member;
        }
    }

    // =====================================
    // Member BST
    // =====================================
    static class MemberBST {

        private Node root;

        // =================================
        // Add
        // =================================
        public boolean add(Member member) {

            if (member == null) {
                return false;
            }

            if (member.memberId == null ||
                    member.memberId.isBlank()) {
                return false;
            }

            // Email 不得為 blank
            if (member.email == null ||
                    member.email.isBlank()) {
                return false;
            }

            if (root == null) {
                root = new Node(member);
                return true;
            }

            Node current = root;

            while (true) {

                int compare =
                        member.memberId.compareTo(
                                current.member.memberId
                        );

                if (compare < 0) {

                    if (current.left == null) {
                        current.left = new Node(member);
                        return true;
                    }

                    current = current.left;

                } else if (compare > 0) {

                    if (current.right == null) {
                        current.right = new Node(member);
                        return true;
                    }

                    current = current.right;

                } else {

                    // memberId 重複
                    return false;
                }
            }
        }

        // =================================
        // Find
        // =================================
        public Member find(String memberId) {

            Node node = findNode(memberId);

            if (node == null) {
                return null;
            }

            return node.member;
        }

        private Node findNode(String memberId) {

            if (memberId == null) {
                return null;
            }

            Node current = root;

            while (current != null) {

                int compare =
                        memberId.compareTo(
                                current.member.memberId
                        );

                if (compare < 0) {

                    current = current.left;

                } else if (compare > 0) {

                    current = current.right;

                } else {

                    return current;
                }
            }

            return null;
        }

        // =================================
        // Update Email
        // =================================
        public boolean updateEmail(
                String memberId,
                String newEmail) {

            // Email 不可以 blank
            if (newEmail == null ||
                    newEmail.isBlank()) {
                return false;
            }

            Node node = findNode(memberId);

            if (node == null) {
                return false;
            }

            node.member.email = newEmail;

            return true;
        }

        // =================================
        // Remove
        // =================================
        public boolean remove(String memberId) {

            if (find(memberId) == null) {
                return false;
            }

            root = removeRecursive(
                    root,
                    memberId
            );

            return true;
        }

        private Node removeRecursive(
                Node node,
                String memberId) {

            if (node == null) {
                return null;
            }

            int compare =
                    memberId.compareTo(
                            node.member.memberId
                    );

            if (compare < 0) {

                node.left = removeRecursive(
                        node.left,
                        memberId
                );

            } else if (compare > 0) {

                node.right = removeRecursive(
                        node.right,
                        memberId
                );

            } else {

                // 沒有 left child
                if (node.left == null) {
                    return node.right;
                }

                // 沒有 right child
                if (node.right == null) {
                    return node.left;
                }

                // Two children：
                // 找右子樹最小的節點
                Node successor =
                        findMin(node.right);

                // 用 successor 的 Member
                // 取代目前 Member
                node.member = successor.member;

                // 再刪除 successor
                node.right = removeRecursive(
                        node.right,
                        successor.member.memberId
                );
            }

            return node;
        }

        private Node findMin(Node node) {

            while (node.left != null) {
                node = node.left;
            }

            return node;
        }

        // =================================
        // Inorder Report
        // =================================
        public void printInorderReport() {

            System.out.println(
                    "=== Member Inorder Report ==="
            );

            if (root == null) {
                System.out.println("(empty)");
                return;
            }

            printInorderReport(root);
        }

        private void printInorderReport(Node node) {

            if (node == null) {
                return;
            }

            printInorderReport(node.left);

            System.out.println(node.member);

            printInorderReport(node.right);
        }
    }

    // =====================================
    // Main
    // =====================================
    public static void main(String[] args) {

        MemberBST index = new MemberBST();

        // =================================
        // Add
        // =================================
        System.out.println("=== Add Test ===");

        System.out.println(
                "Add M003: " +
                index.add(
                        new Member(
                                "M003",
                                "Amy",
                                "amy@example.com"
                        )
                )
        );

        System.out.println(
                "Add M001: " +
                index.add(
                        new Member(
                                "M001",
                                "Bob",
                                "bob@example.com"
                        )
                )
        );

        System.out.println(
                "Add M005: " +
                index.add(
                        new Member(
                                "M005",
                                "Cindy",
                                "cindy@example.com"
                        )
                )
        );

        System.out.println(
                "Add M002: " +
                index.add(
                        new Member(
                                "M002",
                                "David",
                                "david@example.com"
                        )
                )
        );

        System.out.println(
                "Add M004: " +
                index.add(
                        new Member(
                                "M004",
                                "Eric",
                                "eric@example.com"
                        )
                )
        );

        System.out.println();

        // =================================
        // Duplicate ID
        // =================================
        System.out.println(
                "=== Duplicate ID Test ==="
        );

        boolean duplicateResult =
                index.add(
                        new Member(
                                "M003",
                                "Duplicate",
                                "duplicate@example.com"
                        )
                );

        System.out.println(
                "Add duplicate M003: "
                        + duplicateResult
        );

        System.out.println();

        // =================================
        // Blank Email
        // =================================
        System.out.println(
                "=== Blank Email Test ==="
        );

        boolean blankResult =
                index.add(
                        new Member(
                                "M006",
                                "Frank",
                                "   "
                        )
                );

        System.out.println(
                "Add blank email: "
                        + blankResult
        );

        System.out.println();

        // =================================
        // Find
        // =================================
        System.out.println(
                "=== Find Test ==="
        );

        System.out.println(
                "Find M002: "
                        + index.find("M002")
        );

        System.out.println(
                "Find M999: "
                        + index.find("M999")
        );

        System.out.println();

        // =================================
        // Update Email
        // =================================
        System.out.println(
                "=== Update Email Test ==="
        );

        System.out.println(
                "Update M002: "
                        + index.updateEmail(
                                "M002",
                                "david.new@example.com"
                        )
        );

        System.out.println(
                "M002 after update: "
                        + index.find("M002")
        );

        // Blank email 不允許
        System.out.println(
                "Update M002 to blank: "
                        + index.updateEmail(
                                "M002",
                                " "
                        )
        );

        // 不存在的 ID
        System.out.println(
                "Update M999: "
                        + index.updateEmail(
                                "M999",
                                "test@example.com"
                        )
        );

        System.out.println();

        // =================================
        // Inorder
        // =================================
        index.printInorderReport();

        System.out.println();

        // =================================
        // Remove
        // =================================
        System.out.println(
                "=== Remove Test ==="
        );

        System.out.println(
                "Remove M003: "
                        + index.remove("M003")
        );

        System.out.println(
                "Remove missing M999: "
                        + index.remove("M999")
        );

        System.out.println();

        index.printInorderReport();
    }
}