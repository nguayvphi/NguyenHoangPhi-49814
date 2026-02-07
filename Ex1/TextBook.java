/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercise.Ex1;

import java.util.Date;
import java.util.Scanner;

public class TextBook extends Book {

    private String status;

    public TextBook(String bookId, String publisher, Date entryDate,
            double unitPrice, double quantity, String status) {
        super(bookId, publisher, entryDate, unitPrice, quantity);
        this.status = status;
    }

    public TextBook() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public void addBook() {
        super.addBook();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Status: ");
        setStatus(scanner.nextLine());
    }

    @Override
    public void updateBook(String id) {
        super.updateBook(id);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter new Status: ");
        setStatus(scanner.nextLine());
    }

    @Override
    public void displayBook() {
        super.displayBook();
        System.out.println("Status: " + getStatus());
    }
}