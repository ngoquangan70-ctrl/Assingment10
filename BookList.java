/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignmets10;


import java.util.ArrayList;
import java.util.Iterator;

public class BookList {
    private ArrayList<Book> bookList = new ArrayList<>();

    public void addBook(Book book) {
        bookList.add(book);
        System.out.println("Da them sach vao danh sach!");
    }

    public boolean updateBookById(String id) {
        for (Book b : bookList) {
            if (b.updateBookById(id)) {
                System.out.println("Cap nhat thanh cong!");
                return true;
            }
        }
        System.out.println("Khong tim thay sach co ID: " + id);
        return false;
    }

    public boolean deleteBookById(String id) {
        Iterator<Book> it = bookList.iterator();
        while (it.hasNext()) {
            Book b = it.next();
            if (b.getId().equals(id)) {
                it.remove();
                System.out.println("Da xoa sach co ID: " + id);
                return true;
            }
        }
        System.out.println("Khong tim thay sach!");
        return false;
    }

    public Book findBookById(String id) {
        for (Book b : bookList) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public void displayAllBooks() {
        if (bookList.isEmpty()) {
            System.out.println("Danh sach rong!");
        } else {
            for (Book b : bookList) {
                b.displayDetails();
                System.out.println("-----------------");
            }
        }
    }

    public Book findMostExpensiveBook() {
        if (bookList.isEmpty()) return null;
        Book max = bookList.get(0);
        for (Book b : bookList) {
            if (b.calculatePrice() > max.calculatePrice()) {
                max = b;
            }
        }
        return max;
    }

    public void countBooks() {
        int countText = 0, countRef = 0;
        for (Book b : bookList) {
            if (b instanceof TextBook) countText++;
            else if (b instanceof ReferenceBook) countRef++;
        }
        System.out.println("So luong TextBook: " + countText);
        System.out.println("So luong ReferenceBook: " + countRef);
    }
}

