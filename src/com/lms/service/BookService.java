package com.lms.service;

import java.util.Scanner;

import com.lms.dao.BookDAO;

public class BookService {

    private final BookDAO dao = new BookDAO();
    private final Scanner sc = new Scanner(System.in);

    public void addBook() {
        sc.nextLine();

        System.out.print("Enter title: ");
        String title = sc.nextLine();

        System.out.print("Enter author: ");
        String author = sc.nextLine();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        dao.addBook(title, author, qty);
    }

    public void viewBooks() {
        dao.viewBooks();
    }
}
