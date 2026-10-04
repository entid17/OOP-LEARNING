import java.util.Scanner;

abstract class MediaItem {
    protected String id;
    protected String name;

    public MediaItem(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract String getDetails();
}

class Books extends MediaItem {
    private String author;
    private int pages;

    public Books(String id, String name, String author, int pages) {
        super(id, name);
        this.author = author;
        this.pages = pages;
    }

    public String getDetails() {
        return name + " - " + author + " - " + pages;
    }
}

class DVD extends MediaItem {
    private String director;
    private int duration;

    public DVD(String id, String name, String director, int duration) {
        super(id, name);
        this.director = director;
        this.duration = duration;
    }

    public String getDetails() {
        return name + " - " + director + " - " + duration;
    }
}

class LibrarySection<T extends MediaItem> {
    private String sectionName;
    private T[] items;
    private int count;

    public LibrarySection(String sectionName, int capacity) {
        this.sectionName = sectionName;
        // Khởi tạo mảng kiểu Generic thông qua ép kiểu mảng MediaItem
        this.items = (T[]) new MediaItem[capacity];
        this.count = 0;
    }

    public void addItem(T item) {
        if (count < items.length) {
            items[count++] = item;
        }
    }

    public void removeItem(String id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId().equals(id)) {
                for (int j = i; j < count - 1; j++) {
                    items[j] = items[j + 1];
                }
                items[--count] = null;
                break;
            }
        }
    }

    public void display() {
        System.out.println(sectionName + ":");
        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getDetails());
        }
    }
}

class Folder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();

        LibrarySection<Books> bookSection = new LibrarySection<>("Khu vực Sách", n);
        LibrarySection<DVD> dvdSection = new LibrarySection<>("Khu vực DVD", n);

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();

            if (type.equalsIgnoreCase("B")) {
                String author = sc.next();
                int pages = sc.nextInt();
                bookSection.addItem(new Books(id, name, author, pages));
            } else if (type.equalsIgnoreCase("D")) {
                String director = sc.next();
                int duration = sc.nextInt();
                dvdSection.addItem(new DVD(id, name, director, duration));
            }
        }

        bookSection.display();
        System.out.println();
        dvdSection.display();

        sc.close();
    }
}
