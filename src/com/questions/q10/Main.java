package com.questions.q10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Circle circle = new Circle();
        System.out.println("Ray: ");
        double ray = sc.nextDouble();
        circle.Area(ray);
        circle.Perimeter(ray);
        sc.close();
    }
}
