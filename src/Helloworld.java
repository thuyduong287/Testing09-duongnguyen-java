import java.util.Scanner;

public class Helloworld {
    public static void main(String[] args) {
        //nhap so nguyen tu ban phim, kiem tra day là số chẵn hay số lẻ
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter: ");
        int number1 = scanner.nextInt();
        if (number1 % 2 == 0){
            System.out.println("Day la so chan");
        } else {
            System.out.println("Day la so le");
        }

        //kiem tra so am duong
        if (number1 > 0) {
            System.out.println("so nguyen duong");
        } else if (number1 < 0) {
            System.out.println("So am");
        } else {
            System.out.println("So 0");
        }

        // kiem tra so lon nhat trong 3 so
        System.out.println("Nhap so 1: ");
        System.out.println("Nhap so 2: ");
    }
}


