package com.questions.q2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SumTwoNumbers stn = new SumTwoNumbers();
        System.out.print("1st number: ");
        int n1 = sc.nextInt();
        System.out.print("2nd number: ");
        int n2 = sc.nextInt();
        stn.SumNumbers(n1, n2);
        sc.close();
    }
}
