package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        }

    public boolean isNumberEven(int n){
        return n%2 == 0;
    }

    public int factorial(int n){
        if (n == 1){
            return 1;
        }
        else {
            return factorial(n-1);
        }
    }
}
