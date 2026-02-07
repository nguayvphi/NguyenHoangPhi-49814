/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercise.Ex1;

import java.util.ArrayList;

public class BookList {
    ArrayList<Book> bookList = new ArrayList<>();

    public void addBook(Book book) {
        book.addBook();
        bookList.add(book);
        System.out.println("Added successfully.");
    }

    public void updateBook(String id) {
        for (Book book : bookList) {
            if (book.getBookId().equals(id)) {
                book.updateBook(id);                                                //Dua ham book.updateBook(id);
                System.out.println("Updated ID: " + id);                            //de goi ham update cho lop con
                return; 
            }
        }
        System.out.println("Not found ID: " + id);
    }

    public void deleteBookById(String id) {
        boolean removed = bookList.removeIf(book -> book.getBookId().equals(id));
        if (removed) {                                                              //Su dung removeIf de ko bi loi
            System.out.println("Deleted ID: " + id);                                //ConcurrentModificationException
        } else {
            System.out.println("Not found ID: " + id);
        }
    }

    public Book findBookById(String id) {
        for (Book book : bookList) {
            if (book.getBookId().equals(id)) return book;
        }
        return null;
    }

    public void displayAllBooks() {
        if (bookList.isEmpty()) {
            System.out.println("List is empty.");
        } else {
            for (Book book : bookList) {
                book.displayBook();
                System.out.println("");                                             // Xua xuong dong cuong tiep theo
            }
        }
    }
}