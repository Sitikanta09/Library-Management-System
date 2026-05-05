package com.lms.service;

import java.util.Scanner;

import com.lms.dao.MemberDAO;

public class MemberService {

    private final MemberDAO dao = new MemberDAO();
    private final Scanner sc = new Scanner(System.in);

    public void addMember() {

        sc.nextLine();

        System.out.print("Enter member name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        dao.addMember(name, email);
    }
}
