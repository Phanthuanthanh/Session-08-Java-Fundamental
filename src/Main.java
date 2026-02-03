import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static Student[] students;
    static int n = 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== QUAN LY DIEM SINH VIEN =====");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo hoc luc");
            System.out.println("4. Sap xep theo hoc luc giam dan");
            System.out.println("5. Thoat");
            System.out.println("==================================");
            System.out.print("Chon chuc nang: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortByScoreDesc();
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        } while (choice != 5);
    }

    // Chức năng 1: Nhập danh sách sinh viên
    static void inputStudents() {
        System.out.print("Nhap so luong sinh vien: ");
        n = sc.nextInt();
        sc.nextLine();

        students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nSinh vien thu " + (i + 1));

            String id;
            while (true) {
                System.out.print("Nhap ma SV (VD: SV001): ");
                id = sc.nextLine();
                if (id.matches("SV\\d{3}")) {
                    break;
                }
                System.out.println("Ma SV khong hop le");
            }

            System.out.print("Nhap ho ten: ");
            String name = sc.nextLine();

            System.out.print("Nhap diem trung binh: ");
            double score = sc.nextDouble();
            sc.nextLine();

            students[i] = new Student(id, name, score);
        }
    }

    // Chức năng 2: Hiển thị danh sách
    static void displayStudents() {
        if (students == null || n == 0) {
            System.out.println("Danh sach rong");
            return;
        }

        for (Student st : students) {
            System.out.println(st);
        }
    }

    // Chức năng 3: Tìm kiếm theo học lực
    static void searchByRank() {
        if (students == null) {
            System.out.println("Chua co du lieu");
            return;
        }

        System.out.print("Nhap hoc luc can tim (Gioi/Kha/Trung Binh): ");
        String rank = sc.nextLine();

        boolean found = false;
        for (Student st : students) {
            if (st.getRank().equalsIgnoreCase(rank)) {
                System.out.println(st);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay");
        }
    }

    // Chức năng 4: Sắp xếp theo điểm giảm dần (Giỏi -> Khá -> Trung Bình)
    static void sortByScoreDesc() {
        if (students == null) {
            System.out.println("Chua co du lieu");
            return;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (students[i].getScore() < students[j].getScore()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }

        System.out.println("Da sap xep theo hoc luc giam dan");
    }
}
