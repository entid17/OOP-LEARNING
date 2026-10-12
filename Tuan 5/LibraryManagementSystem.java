import java.util.*;

class Bookk {
    private String id;
    private String title;
    private String author;
    private int year;

    public Bookk(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String toString() {
        return String.format("Bookk[ID=%s, Title='%s', Author='%s', Year=%d]", id, title, author, year);
    }
}

class ArrayListLibrary {
    private List<Bookk> books = new ArrayList<>();

    public void addBook(Bookk book) {
        books.add(book);
    }

    public Bookk findBookById(String id) {
        for (Bookk b : books) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public boolean removeBookById(String id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(id)) {
                books.remove(i);
                return true;
            }
        }
        return false;
    }

    public void printBooks() {
        for (Bookk b : books) {
            System.out.println("  " + b);
        }
    }
}

class HashMapLibrary {
    private Map<String, Bookk> books = new HashMap<>();

    public void addBook(Bookk book) {
        books.put(book.getId(), book);
    }

    public Bookk findBookById(String id) {
        return books.get(id);
    }

    public boolean removeBookById(String id) {
        return books.remove(id) != null;
    }

    public void printBooks() {
        for (Bookk b : books.values()) {
            System.out.println("  " + b);
        }
    }
}

class TreeMapLibrary {
    private Map<String, Bookk> books = new TreeMap<>();

    public void addBook(Bookk book) {
        books.put(book.getId(), book);
    }

    public Bookk findBookById(String id) {
        return books.get(id);
    }

    public boolean removeBookById(String id) {
        return books.remove(id) != null;
    }

    public void printBooks() {
        for (Bookk b : books.values()) {
            System.out.println("  " + b);
        }
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        // Tạo sẵn 5 cuốn sách sử dụng lớp Bookk
        Bookk b1 = new Bookk("B03", "Clean Code", "Robert C. Martin", 2008);
        Bookk b2 = new Bookk("B01", "Effective Java", "Joshua Bloch", 2018);
        Bookk b3 = new Bookk("B05", "Design Patterns", "Erich Gamma", 1994);
        Bookk b4 = new Bookk("B02", "Refactoring", "Martin Fowler", 1999);
        Bookk b5 = new Bookk("B04", "The Pragmatic Programmer", "Andrew Hunt", 1999);

        Bookk[] sampleBooks = {b1, b2, b3, b4, b5};

        System.out.println("================ ARRAYLIST ================");
        ArrayListLibrary listLib = new ArrayListLibrary();
        for (Bookk b : sampleBooks) listLib.addBook(b);
        System.out.println("Danh sách ban đầu:");
        listLib.printBooks();

        System.out.println("\nTìm kiếm B02: " + listLib.findBookById("B02"));
        System.out.println("Xóa sách B03: " + (listLib.removeBookById("B03") ? "Thành công" : "Thất bại"));
        System.out.println("Danh sách sau khi xóa:");
        listLib.printBooks();

        System.out.println("\n================ HASHMAP ================");
        HashMapLibrary mapLib = new HashMapLibrary();
        for (Bookk b : sampleBooks) mapLib.addBook(b);
        System.out.println("Danh sách ban đầu:");
        mapLib.printBooks();

        System.out.println("\nTìm kiếm B02: " + mapLib.findBookById("B02"));
        System.out.println("Xóa sách B03: " + (mapLib.removeBookById("B03") ? "Thành công" : "Thất bại"));
        System.out.println("Danh sách sau khi xóa:");
        mapLib.printBooks();

        System.out.println("\n================ TREEMAP ================");
        TreeMapLibrary treeLib = new TreeMapLibrary();
        for (Bookk b : sampleBooks) treeLib.addBook(b);
        System.out.println("Danh sách ban đầu (tự động sắp xếp theo ID):");
        treeLib.printBooks();

        System.out.println("\nTìm kiếm B02: " + treeLib.findBookById("B02"));
        System.out.println("Xóa sách B03: " + (treeLib.removeBookById("B03") ? "Thành công" : "Thất bại"));
        System.out.println("Danh sách sau khi xóa:");
        treeLib.printBooks();
    }
}