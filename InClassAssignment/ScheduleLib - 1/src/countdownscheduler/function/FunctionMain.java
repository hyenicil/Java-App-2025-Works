package countdownscheduler.function;

import java.util.Scanner;

public class FunctionMain {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        int value = scanner.nextInt();
        System.out.println(BinaryFunction.doOperation(10, 20, ((a, b) -> a + b + value)));
    }
}
