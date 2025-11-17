package app;

import java.util.function.Function;
import java.util.function.Supplier;

public class AppRunner {

    public void runAllTasks() {
        runMathTask();
        runLambdaTask();
        runMethodRefTask();
        runSupplierTask();
    }

    private void runMathTask() {
        MathOperation addition = new MathOperation() {
            @Override
            public int operate(int a, int b) { return a + b; }
        };
        System.out.println("Addition (anonymous class): " + addition.operate(10, 20));
    }

    private void runLambdaTask() {
        StringManipulator toUpper = s -> s.toUpperCase();
        System.out.println("Uppercase (lambda): " + toUpper.manipulate("hello kiev"));
    }

    private void runMethodRefTask() {
        Function<String, Integer> counter = StringListProcessor::countUppercase;
        String text = "Java Is Awesome";
        System.out.println("Uppercase count in '" + text + "': " + counter.apply(text));
    }

    private void runSupplierTask() {
        Supplier<Integer> randomSupplier = () -> RandomNumberGenerator.generateRandomNumber(1, 100);
        System.out.println("Random number (1-100): " + randomSupplier.get());
    }
}