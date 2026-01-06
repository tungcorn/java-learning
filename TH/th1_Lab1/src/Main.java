import java.util.Scanner;

public class Main {
    static boolean ktSNT (int n){
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);

        //BT3
//        System.out.println("Nhap ma sinh vien: ");
//        String maSV = x.nextLine();
//
//        System.out.println("Nhap ten sinh vien: ");
//        String tenSV = x.nextLine();
//
//        System.out.println("Nhap nam sinh: ");
//        int namSinh = x.nextInt();
//
//        System.out.println("Nhap diem trung binh: ");
//        double diemTB = x.nextDouble();
//
//        System.out.println(maSV);
//        System.out.println(tenSV);
//        System.out.println(namSinh);
//        System.out.println(diemTB);
        //BT6

        //BT6

        //BT6
//        System.out.println("Nhap n: ");
//        int n = x.nextInt();
//        for(int i = 1; i < n; i++){
//            if (ktSNT(i)) System.out.printf(i + " " );
//        }
        int[] a;
        a = new int[10];
        System.out.println(a[0]);

    }
}