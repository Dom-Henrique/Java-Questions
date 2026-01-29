package com.questions.q7;

public class MultiplicationTable {
    public void multiplicationTable(int n1) {
        for (int i = 1; i <= 10; i++) {
            int result = n1 * i;
            System.out.println(n1 + "*" + i + "=" + result);
        }
    }
}
