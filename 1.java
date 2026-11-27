public static int task1() {
    return 1000000;
}

public static int task2(int a, int b, int c) {
    int d = b * b - (4 * a * c);
    if (d < 0){
        IO.println("нет корней");
    }
    else if (d == 0){
        IO.println((-1 * b) / (2 * a));
    }
    else {
        IO.println((-1 * b + Math.sqrt(d)) / (2 * a));
        IO.println((-1 * b - Math.sqrt(d)) / (2 * a));
    }
    return 0;
}

public static boolean task3(int x){
    int n = x;
    int p = 0;
    int s = 0;
    while (x > 0){
        p = p * 10 + x % 10;
        s += x % 10;
        x /= 10;
    }
    return p == n && s > 10;
}

//task4
//public void f() {
//    // Доступ отовсюду
//}
//
//protected void f() {
//    // Доступ для наследников и пакета
//}
//
//void f() {
//    // Доступ внутри пакета
//}
//
//private void f() {
//    // Доступ только внутри класса
//}

void main() {
    IO.println(task1());
    int a = Integer.parseInt(IO.readln("Введите a: "));
    int b = Integer.parseInt(IO.readln("Введите b: "));
    int c = Integer.parseInt(IO.readln("Введите c: "));
    task2(a, b, c);
    for (int i = 1; i <= 500; i++){
        IO.println(task3(i));
    }
}
