//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String a = new String ("ngu");
        String b = new String ( "ngu");
        System.out.println(a == b);
        System.out.println(a);
        System.out.println(b);
        String c = "ngu";
        String d = "ngu";
        System.out.println(System.identityHashCode(c) + " " + System.identityHashCode(d));
        c = "hoa";
        System.out.println(System.identityHashCode(c) + " " + System.identityHashCode(d));
        System.out.println(System.identityHashCode(a) + " " + System.identityHashCode(b));
        String khanh = "ngu";
        System.out.println(khanh == "ngu");
    }
}