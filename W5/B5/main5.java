package B5;

import java.util.*;

import B5.LibraryManagementSystem.ArrayListLibrary;
import B5.LibraryManagementSystem.HashMapLibrary;
import B5.LibraryManagementSystem.TreeMapLibrary;

class Book {
    private String id;
    private String title;
    private String author;
    private int year;

    public Book(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return String.format("Book[ID=%s | Title=%s | Author=%s | Year=%d]", id, title, author, year);
    }
}

class LibraryManagementSystem {
    static class ArrayListLibrary {
        private List<Book> books = new ArrayList<>();

        public void addBook(Book book) { books.add(book); }

        public Book findById(String id) {
            for (Book b : books) {
                if (b.getId().equals(id)) return b;
            }
            return null;
        }

        public boolean deleteById(String id) {
            Book b = findById(id);
            if (b != null) {
                books.remove(b);
                return true;
            }
            return false;
        }

        public void printBooks() {
            for (Book b : books) System.out.println(b);
        }
    }

    static class HashMapLibrary {
        private Map<String, Book> books = new HashMap<>();

        public void addBook(Book book) { books.put(book.getId(), book); }

        public Book findById(String id) { return books.get(id); }

        public boolean deleteById(String id) {
            return books.remove(id) != null;
        }

        public void printBooks() {
            for (Book b : books.values()) System.out.println(b);
        }
    }

    static class TreeMapLibrary {
        private Map<String, Book> books = new TreeMap<>();

        public void addBook(Book book) { books.put(book.getId(), book); }

        public Book findById(String id) { return books.get(id); }

        public boolean deleteById(String id) {
            return books.remove(id) != null;
        }

        public void printBooks() {
            for (Book b : books.values()) System.out.println(b);
        }
    }
}

public class main5 {
    public static void main(String[] args) {
        List<Book> sampleBooks = Arrays.asList(
            new Book("B03", "Clean Code", "Robert C. Martin", 2008),
            new Book("B01", "Java Core", "Cay S. Horstmann", 2018),
            new Book("B05", "Design Patterns", "Erich Gamma", 1994),
            new Book("B02", "Effective Java", "Joshua Bloch", 2017),
            new Book("B04", "Refactoring", "Martin Fowler", 1999)
        );

        System.out.println("ArrayList");
        ArrayListLibrary listLib = new ArrayListLibrary();
        sampleBooks.forEach(listLib::addBook);
        System.out.println("Danh sách ban đầu:");
        listLib.printBooks();
        System.out.println("Tìm sách B02: " + listLib.findById("B02"));
        listLib.deleteById("B02");
        System.out.println("Danh sách sau khi xóa B02:");
        listLib.printBooks();

        System.out.println("\nHashMap");
        HashMapLibrary hashLib = new HashMapLibrary();
        sampleBooks.forEach(hashLib::addBook);
        System.out.println("Danh sách ban đầu:");
        hashLib.printBooks();
        System.out.println("Tìm sách B02: " + hashLib.findById("B02"));
        hashLib.deleteById("B02");
        System.out.println("Danh sách sau khi xóa B02:");
        hashLib.printBooks();

        System.out.println("\nTreeMap");
        TreeMapLibrary treeLib = new TreeMapLibrary();
        sampleBooks.forEach(treeLib::addBook);
        System.out.println("Danh sách ban đầu (Tự động sắp xếp theo ID):");
        treeLib.printBooks();
        System.out.println("Tìm sách B02: " + treeLib.findById("B02"));
        treeLib.deleteById("B02");
        System.out.println("Danh sách sau khi xóa B02:");
        treeLib.printBooks();
    }
}
