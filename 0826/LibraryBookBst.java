import java.util.ArrayList;
import java.util.List;

public class LibraryBookBst {

    // =========================
    // Book
    // =========================
    static class Book {
        String isbn;
        String title;
        String author;
        boolean available;

        Book(String isbn, String title, String author) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;

            // 新增的書預設可以借
            this.available = true;
        }

        @Override
        public String toString() {
            return isbn
                + " | "
                + title
                + " | "
                + author
                + " | "
                + (available ? "AVAILABLE" : "BORROWED");
        }
    }

    // =========================
    // Node
    // =========================
    static class Node {
        Book book;
        Node left;
        Node right;

        Node(Book book) {
            this.book = book;
        }
    }

    // =========================
    // Book BST
    // =========================
    static class BookBst {

        Node root;

        // =====================
        // add
        // =====================
        public boolean add(
                String isbn,
                String title,
                String author) {

            Book book =
                new Book(isbn, title, author);

            if (root == null) {
                root = new Node(book);
                return true;
            }

            Node current = root;

            while (true) {

                int compare =
                    isbn.compareTo(
                        current.book.isbn
                    );

                // duplicate ISBN
                if (compare == 0) {
                    return false;
                }

                if (compare < 0) {

                    if (current.left == null) {
                        current.left =
                            new Node(book);

                        return true;
                    }

                    current = current.left;

                } else {

                    if (current.right == null) {
                        current.right =
                            new Node(book);

                        return true;
                    }

                    current = current.right;
                }
            }
        }

        // =====================
        // find
        // =====================
        public Book find(String isbn) {

            Node current = root;

            while (current != null) {

                int compare =
                    isbn.compareTo(
                        current.book.isbn
                    );

                if (compare == 0) {
                    return current.book;
                }

                if (compare < 0) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }

            return null;
        }

        // =====================
        // borrow
        // =====================
        public boolean borrow(String isbn) {

            Book book = find(isbn);

            // 找不到
            if (book == null) {
                return false;
            }

            // 已經借出
            if (!book.available) {
                return false;
            }

            book.available = false;

            return true;
        }

        // =====================
        // returnBook
        // =====================
        public boolean returnBook(String isbn) {

            Book book = find(isbn);

            // 找不到
            if (book == null) {
                return false;
            }

            // 本來就沒有借出
            if (book.available) {
                return false;
            }

            book.available = true;

            return true;
        }

        // =====================
        // remove
        // =====================
        public boolean remove(String isbn) {

            Book book = find(isbn);

            // 找不到
            if (book == null) {
                return false;
            }

            // 借出中的書不能刪除
            if (!book.available) {
                System.out.println(
                    "Remove failed: book is borrowed."
                );

                return false;
            }

            root =
                removeRecursive(root, isbn);

            return true;
        }

        private Node removeRecursive(
                Node node,
                String isbn) {

            if (node == null) {
                return null;
            }

            int compare =
                isbn.compareTo(
                    node.book.isbn
                );

            if (compare < 0) {

                node.left =
                    removeRecursive(
                        node.left,
                        isbn
                    );

            } else if (compare > 0) {

                node.right =
                    removeRecursive(
                        node.right,
                        isbn
                    );

            } else {

                // Case 1:
                // 沒有左 child
                if (node.left == null) {
                    return node.right;
                }

                // Case 2:
                // 沒有右 child
                if (node.right == null) {
                    return node.left;
                }

                // Case 3:
                // 有兩個 children
                Node successor =
                    findMin(node.right);

                node.book =
                    successor.book;

                node.right =
                    removeRecursive(
                        node.right,
                        successor.book.isbn
                    );
            }

            return node;
        }

        // =====================
        // 找最小 Node
        // =====================
        private Node findMin(Node node) {

            Node current = node;

            while (current.left != null) {
                current = current.left;
            }

            return current;
        }

        // =====================
        // range query
        // =====================
        public List<Book> rangeQuery(
                String low,
                String high) {

            List<Book> result =
                new ArrayList<>();

            rangeRecursive(
                root,
                low,
                high,
                result
            );

            return result;
        }

        private void rangeRecursive(
                Node node,
                String low,
                String high,
                List<Book> result) {

            if (node == null) {
                return;
            }

            String isbn =
                node.book.isbn;

            // 左邊可能還有符合的資料
            if (isbn.compareTo(low) > 0) {

                rangeRecursive(
                    node.left,
                    low,
                    high,
                    result
                );
            }

            // low <= isbn <= high
            if (isbn.compareTo(low) >= 0
                    &&
                isbn.compareTo(high) <= 0) {

                result.add(node.book);
            }

            // 右邊可能還有符合的資料
            if (isbn.compareTo(high) < 0) {

                rangeRecursive(
                    node.right,
                    low,
                    high,
                    result
                );
            }
        }

        // =====================
        // inorder report
        // =====================
        public void printInorderReport() {

            System.out.println(
                "=== Library Inorder Report ==="
            );

            if (root == null) {
                System.out.println("Empty");
                return;
            }

            inorder(root);
        }

        private void inorder(Node node) {

            if (node == null) {
                return;
            }

            inorder(node.left);

            System.out.println(node.book);

            inorder(node.right);
        }
    }

    // =========================
    // main
    // =========================
    public static void main(String[] args) {

        BookBst library =
            new BookBst();

        // =====================
        // Add
        // =====================

        System.out.println(
            "=== Add Books ==="
        );

        System.out.println(
            "Add 978003: " +
            library.add(
                "978003",
                "Data Structures",
                "Alice"
            )
        );

        System.out.println(
            "Add 978001: " +
            library.add(
                "978001",
                "Java Programming",
                "Bob"
            )
        );

        System.out.println(
            "Add 978005: " +
            library.add(
                "978005",
                "Algorithms",
                "Carol"
            )
        );

        System.out.println(
            "Add 978002: " +
            library.add(
                "978002",
                "Computer Networks",
                "David"
            )
        );

        System.out.println(
            "Add 978004: " +
            library.add(
                "978004",
                "Database Systems",
                "Eva"
            )
        );

        // duplicate
        System.out.println(
            "Duplicate 978003: " +
            library.add(
                "978003",
                "Duplicate",
                "Unknown"
            )
        );

        System.out.println();

        // =====================
        // Find
        // =====================

        System.out.println(
            "=== Find Test ==="
        );

        Book found =
            library.find("978002");

        System.out.println(
            "Find 978002: " +
            (found != null
                ? found
                : "Not found")
        );

        found =
            library.find("999999");

        System.out.println(
            "Find 999999: " +
            (found != null
                ? found
                : "Not found")
        );

        System.out.println();

        // =====================
        // Borrow
        // =====================

        System.out.println(
            "=== Borrow Test ==="
        );

        System.out.println(
            "Borrow 978002: " +
            library.borrow("978002")
        );

        System.out.println(
            "Borrow 978002 again: " +
            library.borrow("978002")
        );

        System.out.println(
            "Book status: " +
            library.find("978002")
        );

        System.out.println();

        // =====================
        // Remove borrowed book
        // =====================

        System.out.println(
            "=== Remove Borrowed Book ==="
        );

        System.out.println(
            "Remove 978002: " +
            library.remove("978002")
        );

        System.out.println();

        // =====================
        // Return Book
        // =====================

        System.out.println(
            "=== Return Test ==="
        );

        System.out.println(
            "Return 978002: " +
            library.returnBook("978002")
        );

        System.out.println(
            "Return 978002 again: " +
            library.returnBook("978002")
        );

        System.out.println();

        // =====================
        // Remove after return
        // =====================

        System.out.println(
            "=== Remove After Return ==="
        );

        System.out.println(
            "Remove 978002: " +
            library.remove("978002")
        );

        System.out.println(
            "Find after remove: " +
            library.find("978002")
        );

        System.out.println();

        // =====================
        // Range Query
        // =====================

        System.out.println(
            "=== Range 978001 ~ 978004 ==="
        );

        List<Book> books =
            library.rangeQuery(
                "978001",
                "978004"
            );

        for (Book book : books) {
            System.out.println(book);
        }

        System.out.println();

        // =====================
        // Inorder
        // =====================

        library.printInorderReport();
    }
}