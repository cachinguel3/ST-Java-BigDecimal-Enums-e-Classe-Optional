package enumeration;

import java.util.function.BiFunction;

public enum OperationEnum {

    SUM(Integer::sum, "+"),
    SUBTRACTION( (Integer a, Integer b) -> a - b, "-"),
    MULTIPLY((Integer a, Integer b) -> a * b, "*"),
    DIVISION((Integer a, Integer b) -> a / b, "/");
    private final BiFunction<Integer, Integer, Integer> calculate;

    private final String symbol;

    OperationEnum(BiFunction<Integer, Integer, Integer> calculate, String symbol) {
        this.calculate = calculate;
        this.symbol = symbol;
    }

    public BiFunction<Integer, Integer, Integer> getCalculate() {
        return calculate;
    }

    public String getSymbol() {
        return symbol;
    }

    public int apply(int a, int b) {
        return calculate.apply(a, b);
    }

    public static void printMultiplicationTable(int a, int until) {
        for (int b = 1; b <= until; b++) {
            int result = MULTIPLY.apply(a, b);
            System.out.println(a + " * " + b + " = " + result);
        }
    }

    public BiFunction<Integer, Integer, Integer> getCalculate() {
        return calculate;
    }

    public String getSymbol() {
        return symbol;
    }
}
