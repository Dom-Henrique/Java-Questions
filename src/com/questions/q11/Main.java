package com.questions.q11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Average average = new Average();
        Scanner sc = new Scanner(System.in);
        System.out.println("1st: ");
        int n1 = sc.nextInt();
        System.out.println("2nd: ");
        int n2 = sc.nextInt();
        System.out.println("3rd: ");
        int n3 = sc.nextInt();
        average.averageThreeN(n1, n2, n3);
        sc.close();
    }
}
