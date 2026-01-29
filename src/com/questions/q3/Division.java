package com.questions.q3;

public class Division {
    public void division(int n1, int n2){
        if (n2 == 0){
            System.out.println("Não se pode dividir por zero");
        } else{
            int result = n1/n2;
            System.out.println(result);
        }
    }
}
