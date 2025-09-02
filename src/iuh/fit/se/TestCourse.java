package iuh.fit.se;

import java.util.ArrayList;
import java.util.Scanner;

public class TestCourse {

    private static Scanner scanner = new Scanner(System.in);
    private static CourseList courseList = new CourseList();

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    removeCourse();
                    break;
                case 3:
                    printCourses(courseList.getCourses());
                    break;
                case 4:
                    searchCourseById();
                    break;
                case 5:
                    searchCoursesByTitle();
                    break;
                case 6:
                    searchCoursesByDepartment();
                    break;
                case 7:
                    sortAndPrintByTitle();
                    break;
                case 8:
                    findMaxCreditCourse();
                    break;
                case 9:
                    findDepartmentWithMostCourses();
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n--- QUẢN LÝ KHÓA HỌC ---");
        System.out.println("1. Thêm khóa học");
        System.out.println("2. Xóa khóa học");
        System.out.println("3. In danh sách khóa học");
        System.out.println("4. Tìm khóa học theo mã");
        System.out.println("5. Tìm khóa học theo tên");
        System.out.println("6. Tìm khóa học theo khoa phụ trách");
        System.out.println("7. Sắp xếp khóa học theo tên");
        System.out.println("8. Tìm khóa học có số tín chỉ lớn nhất");
        System.out.println("9. Tìm khoa phụ trách có nhiều khóa học nhất");
        System.out.println("0. Thoát");
        System.out.print("Lựa chọn: ");
    }

    private static void addCourse() {
        try {
            System.out.print("Nhập mã khóa học: ");
            String id = scanner.nextLine();
            System.out.print("Nhập tên khóa học: ");
            String title = scanner.nextLine();
            System.out.print("Nhập số tín chỉ: ");
            int credit = Integer.parseInt(scanner.nextLine());
            System.out.print("Nhập khoa phụ trách: ");
            String department = scanner.nextLine();

            Course course = new Course(id, credit, title, department);
            if (courseList.addCourse(course)) {
                System.out.println("Thêm khóa học thành công!");
            }
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private static void removeCourse() {
        System.out.print("Nhập mã khóa học cần xóa: ");
        String id = scanner.nextLine();
        if (courseList.removeCourse(id)) {
            System.out.println("Xóa khóa học thành công!");
        }
    }

    private static void printCourses(ArrayList<Course> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Danh sách khóa học trống.");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-15s\n", "Mã", "Tên khóa học", "TC", "Khoa");
        for (Course c : list) {
            System.out.println(c.toString());
        }
    }

    private static void searchCourseById() {
        System.out.print("Nhập mã khóa học cần tìm: ");
        String id = scanner.nextLine();
        Course c = courseList.findCourseById(id);
        if (c != null) {
            System.out.printf("%-10s %-20s %-5s %-15s\n", "Mã", "Tên khóa học", "TC", "Khoa");
            System.out.println(c.toString());
        } else {
            System.out.println("Không tìm thấy khóa học với mã " + id);
        }
    }

    private static void searchCoursesByTitle() {
        System.out.print("Nhập tên khóa học cần tìm (tìm tương đối): ");
        String keyword = scanner.nextLine();
        ArrayList<Course> list = courseList.findCoursesByTitle(keyword);
        printCourses(list);
    }

    private static void searchCoursesByDepartment() {
        System.out.print("Nhập khoa phụ trách cần tìm: ");
        String department = scanner.nextLine();
        ArrayList<Course> list = courseList.findCoursesByDepartment(department);
        printCourses(list);
    }

    private static void sortAndPrintByTitle() {
        ArrayList<Course> sortedList = courseList.sortCoursesByTitle();
        System.out.println("Danh sách khóa học sau khi sắp xếp theo tên:");
        printCourses(sortedList);
    }

    private static void findMaxCreditCourse() {
        Course c = courseList.findCourseWithMaxCredit();
        if (c != null) {
            System.out.println("Khóa học có số tín chỉ lớn nhất:");
            System.out.printf("%-10s %-20s %-5s %-15s\n", "Mã", "Tên khóa học", "TC", "Khoa");
            System.out.println(c.toString());
        } else {
            System.out.println("Danh sách khóa học trống.");
        }
    }

    private static void findDepartmentWithMostCourses() {
        String dept = courseList.findDepartmentWithMostCourses();
        if (dept != null) {
            System.out.println("Khoa phụ trách có nhiều khóa học nhất: " + dept);
        } else {
            System.out.println("Danh sách khóa học trống.");
        }
    }
}
