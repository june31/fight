package tools.function;

@FunctionalInterface
public interface BiIntToLongFunction {
    long apply(int x, int y);
}
