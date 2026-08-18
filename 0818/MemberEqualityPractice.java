import java.util.Objects;

class LibraryMember {

    private String memberId;
    private String name;
    private String email;

    public LibraryMember(String memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
    }

    // 1. Override toString()
    @Override
    public String toString() {
        return "會員編號：" + memberId
                + "，姓名：" + name
                + "，Email：" + email;
    }

    // 2. Override equals()
    // 只使用 memberId 判斷是否為同一個會員
    @Override
    public boolean equals(Object obj) {

        // 是否為同一個物件
        if (this == obj) {
            return true;
        }

        // null 或不是 LibraryMember
        if (!(obj instanceof LibraryMember)) {
            return false;
        }

        LibraryMember other = (LibraryMember) obj;

        return Objects.equals(this.memberId, other.memberId);
    }

    // 2. Override hashCode()
    // 必須跟 equals() 使用相同欄位
    @Override
    public int hashCode() {
        return Objects.hash(memberId);
    }
}


public class MemberEqualityPractice {

    public static void main(String[] args) {

        // 3. 建立兩個 ID 相同但 Email 不同的會員
        LibraryMember member1 = new LibraryMember(
                "M001",
                "王小明",
                "ming@gmail.com"
        );

        LibraryMember member2 = new LibraryMember(
                "M001",
                "王小明",
                "ming@yahoo.com"
        );

        System.out.println("=== 會員資料 ===");
        System.out.println(member1);
        System.out.println(member2);

        // 4. 比較 == 與 equals()
        System.out.println("\n=== 身分比較 ===");

        System.out.println("member1 == member2："
                + (member1 == member2));

        System.out.println("member1.equals(member2)："
                + member1.equals(member2));

        // 測試 null
        System.out.println("\n=== null 測試 ===");

        System.out.println("member1.equals(null)："
                + member1.equals(null));
    }
}