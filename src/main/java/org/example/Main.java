package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        // Icke war auch hier
        }

    public boolean isNumberEven(int n){
        return n%2 == 0;
    }

    public int factorial(int n){
        return n <= 1 ? 1 : n * factorial(n-1);
    }
}
