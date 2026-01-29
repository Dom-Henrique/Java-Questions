package com.questions.q7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MultiplicationTable mt = new MultiplicationTable();
        System.out.println("Number: ");
        int n1 = sc.nextInt();
        mt.multiplicationTable(n1);
    }
}
