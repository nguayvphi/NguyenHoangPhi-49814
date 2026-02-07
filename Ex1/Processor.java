/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercise.Ex1;

import Exercise.Ex1.ReferenceBook;
import Exercise.Ex1.TextBook;
import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookList bookList = new BookList();
        while (true) {
            System.out.println("0. Exit"
                    + "\n1. Add new book"
                    + "\n2. Update book by ID"
                    + "\n3. Delete book by ID"
                    + "\n4. Find book by ID"
                    + "\n5. Display all books"
                    + "\nChoose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Choose book type: "
                            + "\n1. TextBook "
                            + "\n2. ReferenceBook");
                    int bookType = Integer.parseInt(scanner.nextLine());    //toi uu lai doan case 1 de sau nay 
                    if (bookType == 1) {                                    //t co the de dang them book moi ma
                        bookList.addBook(new TextBook());                   //ko can sau lai ca doan code
                    } else if (bookType == 2) {
                        bookList.addBook(new ReferenceBook());
                    }
                    break;
                case 2:
                    System.out.print("Enter book ID to update: ");
                    String updateId = scanner.nextLine();
                    bookList.updateBook(updateId);
                    break;
                case 3:
                    System.out.print("Enter book ID to delete: ");
                    String deleteId = scanner.nextLine();
                    bookList.deleteBookById(deleteId);
                    break;
                case 4:
                    System.out.print("Enter book ID to find: ");
                    String findId = scanner.nextLine();
                    Book foundBook = bookList.findBookById(findId);
                    if (foundBook != null) {
                        foundBook.displayBook();
                    }
                    break;
                case 5:
                    bookList.displayAllBooks();
                    break;
                case 0:
                    System.out.println("Exit");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
