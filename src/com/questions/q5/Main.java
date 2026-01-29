package com.questions.q5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product product = new Product();
        System.out.println("1st: ");
        int n1 = sc.nextInt();
        System.out.println("2nd: ");
        int n2 = sc.nextInt();
        product.product(n1, n2);
        sc.close();
    }
}
