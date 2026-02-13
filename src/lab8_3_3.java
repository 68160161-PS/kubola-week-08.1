import java.util.Scanner;

public class lab8_3_3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] st = new Student[10];

        for (int i = 0; i < 10; i++) {
            System.out.println("\n===== Student " + (i + 1) + " =====");
            st[i] = new Student();
            st[i].readData(sc);
            st[i].findTotal();
            st[i].computeGrade();
        }

        System.out.println("\n=========== All Students Report ===========");
        for (int i = 0; i < 10; i++) {
            st[i].showReport();
        }

        sc.close();
    }
}
