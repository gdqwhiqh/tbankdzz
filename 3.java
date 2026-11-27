public class MathUtils {
    public static int add(int a, int b){
        return a + b;
    }
}

public class Counter {
    public static int count = 0;
    public Counter() {
        count++;
    }
}

public class Constants {
    public static final double PI = 3.14159;
}

void main(){
    int summ  = MathUtils.add(10, 59);
    IO.println(summ);
    new Counter();
    new Counter();
    new Counter();
    new Counter();
    new Counter();
    new Counter();
    IO.println(Counter.count);
    double r = 5.0;
    double s = Constants.PI * r * r;
    IO.println(s);
}
