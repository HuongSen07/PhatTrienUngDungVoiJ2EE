import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Book> listBook = new ArrayList<>();

        while (true) {
            printMenu();
            System.out.print("Chọn chức năng: ");
            int choice = readInt(sc);

            // switch expression (Java 14+). Nếu bạn dùng Java 8/11, đổi sang switch thường.
            switch (choice) {
                case 1 -> addBook(sc, listBook);
                case 2 -> deleteBook(sc, listBook);
                case 3 -> updateBook(sc, listBook);
                case 4 -> printAll(listBook);
                case 5 -> findTitleContainsLapTrinh(listBook);
                case 6 -> findFirstPriceOver1e6AndAuthorContainsP(listBook);
                case 7 -> listBooksBy10Authors(sc, listBook);
                case 8 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }

            System.out.println();
        }
    }

    static void printMenu() {
        System.out.println("""
                Chương trình quản lý sách
                1. Thêm 1 cuốn sách
                2. Xóa 1 cuốn sách
                3. Thay đổi cuốn sách
                4. Xuất thông tin tất cả các cuốn sách
                5. Tìm cuốn sách có tựa đề chứa chữ "Lập trình" (không phân biệt hoa thường)
                6. Lấy sách: giá > 1_000_000 và tác giả có chứa kí tự P (lấy tối đa 1)
                7. Nhập 10 tác giả cần tìm, liệt kê các cuốn sách thuộc các tác giả này
                8. Thoát
                """);
    }

    // 1. Thêm 1 cuốn sách
    static void addBook(Scanner sc, List<Book> listBook) {
        Book b = new Book();
        b.input(sc);

        boolean existed = listBook.stream().anyMatch(x -> x.getId() == b.getId());
        if (existed) {
            System.out.println("Mã sách đã tồn tại. Không thêm được.");
            return;
        }

        listBook.add(b);
        System.out.println("Đã thêm sách.");
    }

    // 2. Xóa 1 cuốn sách (theo mã)
    static void deleteBook(Scanner sc, List<Book> listBook) {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        System.out.print("Nhập mã sách cần xóa: ");
        int id = readInt(sc);

        boolean removed = listBook.removeIf(b -> b.getId() == id);
        System.out.println(removed ? "Đã xóa." : "Không tìm thấy mã sách.");
    }

    // 3. Thay đổi cuốn sách (theo mã)
    static void updateBook(Scanner sc, List<Book> listBook) {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        System.out.print("Nhập mã sách cần sửa: ");
        int id = readInt(sc);

        Book found = listBook.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        if (found == null) {
            System.out.println("Không tìm thấy mã sách.");
            return;
        }

        System.out.println("Nhập thông tin mới (bạn có thể nhập lại toàn bộ):");
        Book temp = new Book();
        temp.input(sc);

        // đảm bảo không trùng id với sách khác (trừ chính nó)
        boolean idClash = listBook.stream()
                .anyMatch(b -> b.getId() == temp.getId() && b != found);

        if (idClash) {
            System.out.println("Mã sách mới bị trùng với sách khác. Hủy cập nhật.");
            return;
        }

        found.setId(temp.getId());
        found.setTitle(temp.getTitle());
        found.setAuthor(temp.getAuthor());
        found.setPrice(temp.getPrice());

        System.out.println("Đã cập nhật.");
    }

    // 4. Xuất tất cả
    static void printAll(List<Book> listBook) {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        // Lambda + method reference
        listBook.forEach(Book::output);
    }

    // 5. Tìm sách có tựa đề chứa "Lập trình" không phân biệt hoa thường
    static void findTitleContainsLapTrinh(List<Book> listBook) {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        String key = "lập trình";
        List<Book> rs = listBook.stream()
                .filter(b -> b.getTitle() != null && b.getTitle().toLowerCase().contains(key))
                .toList();

        if (rs.isEmpty()) {
            System.out.println("Không có sách nào thỏa điều kiện.");
        } else {
            rs.forEach(Book::output);
        }
    }

    // 6. Lấy sách: giá > 1e6 và tác giả chứa kí tự P, lấy tối đa 1
    static void findFirstPriceOver1e6AndAuthorContainsP(List<Book> listBook) {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        Book rs = listBook.stream()
                .filter(b -> b.getPrice() > 1_000_000)
                .filter(b -> b.getAuthor() != null && b.getAuthor().contains("P"))
                .findFirst()
                .orElse(null);

        if (rs == null) {
            System.out.println("Không tìm thấy sách thỏa điều kiện.");
        } else {
            rs.output();
        }
    }

    // 7. Nhập 10 tác giả cần tìm, liệt kê sách thuộc các tác giả này
    static void listBooksBy10Authors(Scanner sc, List<Book> listBook) {
        if (listBook.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        Set<String> authorsNeed = new HashSet<>();
        for (int i = 1; i <= 10; i++) {
            System.out.print("Nhập tác giả thứ " + i + ": ");
            String a = sc.nextLine().trim();
            if (!a.isEmpty()) authorsNeed.add(a);
        }

        if (authorsNeed.isEmpty()) {
            System.out.println("Không có tác giả nào được nhập.");
            return;
        }

        // Gợi ý trong đề: lọc tác giả nằm trong tập Set
        List<Book> rs = listBook.stream()
                .filter(b -> b.getAuthor() != null && authorsNeed.contains(b.getAuthor()))
                .toList();

        if (rs.isEmpty()) {
            System.out.println("Không có cuốn sách nào thuộc các tác giả đã nhập.");
        } else {
            rs.forEach(Book::output);
        }
    }

    static int readInt(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.print("Sai định dạng. Nhập lại số nguyên: ");
            }
        }
    }
}
