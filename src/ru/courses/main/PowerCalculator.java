package ru.courses.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class PowerCalculator {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Нужно 2 числа: основание и степень");
            return;
        }

        try {
            double result = pow(parseInt(args[0]), parseInt(args[1]));
            System.out.println(args[0] + " ^ " + args[1] + " = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Аргументы должны быть целыми числами");
        }
    }
}