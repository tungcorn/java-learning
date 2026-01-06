//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyTime time1 = new MyTime(22, 59, 59);
        System.out.println(time1.nextSecond());
    }
}