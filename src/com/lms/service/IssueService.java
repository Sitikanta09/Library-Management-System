package com.lms.service;

import com.lms.dao.IssueDAO;
import java.util.Scanner;

public class IssueService {

    private final IssueDAO dao = new IssueDAO();
    private final Scanner sc = new Scanner(System.in);

    public void issueBook() {
        System.out.print("Enter book ID: ");
        int bookId = sc.nextInt();

        System.out.print("Enter member ID: ");
        int memberId = sc.nextInt();

        dao.issueBook(bookId, memberId);
    }

    public void returnBook() {
        System.out.print("Enter issue ID: ");
        int issueId = sc.nextInt();

        dao.returnBook(issueId);
    }
}
