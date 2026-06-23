import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập cân nặng: ");
        float canNang = sc.nextFloat();
        System.out.print("Nhập chiều cao: ");
        float chieuCao = sc.nextFloat();

        float bmi = canNang / (float) Math.pow(chieuCao, 2);

        System.out.printf("Chỉ số BMI = %.2f", bmi);
    }
}