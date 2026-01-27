import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;

    public Book() {
    }

    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Nhập 1 cuốn sách
    public void input(Scanner sc) {
        System.out.print("Nhập mã sách: ");
        this.id = readInt(sc);

        System.out.print("Nhập tên sách: ");
        this.title = sc.nextLine().trim();

        System.out.print("Nhập tác giả: ");
        this.author = sc.nextLine().trim();

        System.out.print("Nhập đơn giá: ");
        this.price = readDouble(sc);
    }

    // Xuất 1 cuốn sách (dùng text block + formatted)
    public void output() {
        String msg = """
                Book: id=%d, title=%s, author=%s, price=%.2f
                """.formatted(id, title, author, price);
        System.out.print(msg);
    }

    @Override
    public String toString() {
        return "Book{id=%d, title='%s', author='%s', price=%.2f}"
                .formatted(id, title, author, price);
    }

    private int readInt(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.print("Sai định dạng. Nhập lại số nguyên: ");
            }
        }
    }

    private double readDouble(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Double.parseDouble(s);
            } catch (Exception e) {
                System.out.print("Sai định dạng. Nhập lại số thực: ");
            }
        }
    }
}
