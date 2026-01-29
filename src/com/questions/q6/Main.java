package com.questions.q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Arithmetic ar = new Arithmetic();
        System.out.println("1st: ");
        int n1 = sc.nextInt();
        System.out.println("2nd: ");
        int n2 = sc.nextInt();
        ar.arithmetic(n1, n2);
        sc.close();
    }
}
