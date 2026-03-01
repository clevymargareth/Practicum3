import java.util.Scanner;

public class DosenDemo06 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input number of lecturers: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        Dosen06[] arrayOfDosen = new Dosen06[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("Lecturer-" + (i + 1));
            System.out.print("Code   : ");
            String code = sc.nextLine();
            System.out.print("Name   : ");
            String name = sc.nextLine();
            System.out.print("Gender (true=Male, false=Female): ");
            boolean gender = sc.nextBoolean();
            System.out.print("Age    : ");
            int age = sc.nextInt();
            sc.nextLine();

            arrayOfDosen[i] = new Dosen06(code, name, gender, age);
            System.out.println();
        }

        DataDosen06 data = new DataDosen06();

        System.out.println("=== ALL LECTURERS ===");
        data.dataAllDosen(arrayOfDosen);

        data.numberOfLecturersPerGender(arrayOfDosen);
        data.averageAgePerGender(arrayOfDosen);
        data.infoDosenPalingTua(arrayOfDosen);
        data.infoDosenPalingMuda(arrayOfDosen);
    }
}