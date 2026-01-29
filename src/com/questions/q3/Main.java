package com.questions.q3;
import com.questions.q2.SumTwoNumbers;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Division div = new Division();
        System.out.print("1st number: ");
        int n1 = sc.nextInt();
        System.out.print("2nd number: ");
        int n2 = sc.nextInt();
        div.division(n1, n2);
        sc.close();
    }
}
