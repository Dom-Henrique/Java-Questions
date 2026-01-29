package com.questions.q6;

public class Arithmetic {
    public void arithmetic(int n1, int n2){
        int sum = n1+n2;
        int sub = n1-n2;
        int prod = n1*n2;
        System.out.println(sum);
        System.out.println(sub);
        System.out.println(prod);
        if (n2!=0){
            int div = n1/n2;
            System.out.println(div);
        }
        else{
            System.out.println("Não pode dividir por zero");
        }
        int mod = n1 % n2;
        System.out.println(mod);
    }
}
