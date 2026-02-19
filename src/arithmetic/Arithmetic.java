/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arithmetic;

public class Arithmetic {

    public static void main(String[] args) {

        ArithmeticBase r = new ArithmeticBase();

        double a = 10;
        double b = 5;

        System.out.println("PLUS: " + r.calculate(a,b,Operation.PLUS));
        System.out.println("MINUS: " + r.calculate(a,b,Operation.MINUS));
        System.out.println("TIMES: " + r.calculate(a,b,Operation.TIMES));
        System.out.println("DIVIDE: " + r.calculate(a,b,Operation.DIVIDE));
    }
}


