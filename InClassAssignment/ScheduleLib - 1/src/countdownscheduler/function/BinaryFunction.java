package countdownscheduler.function;

public class BinaryFunction {

    public static int doOperation(int a, int b, IFunction function) {
        System.out.printf("%d, %d\n", a, b);
        return function.add(a, b);
    }

}
