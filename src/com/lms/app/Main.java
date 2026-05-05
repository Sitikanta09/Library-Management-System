package com.lms.app;

import java.util.Scanner;

import com.lms.service.BookService;
import com.lms.service.IssueService;
import com.lms.service.MemberService;

public class Main {

    public static void main(String[] args) {

        BookService bookService = new BookService();
        MemberService memberService = new MemberService();
        IssueService issueService = new IssueService();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> bookService.addBook();
                case 2 -> bookService.viewBooks();
                case 3 -> memberService.addMember();
                case 4 -> issueService.issueBook();
                case 5 -> issueService.returnBook();
                case 6 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println(" Invalid choice");
            }
        }
    }
}
