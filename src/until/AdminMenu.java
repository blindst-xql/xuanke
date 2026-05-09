package until;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminMenu {
    /**
     * 显示管理员主菜单
     */
    public static void ShowMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("_________________________");
            System.out.println("      欢迎使用选课系统         ");
            System.out.println("    1.课程管理");
            System.out.println("    2.学生管理");
            System.out.println("    3.教师管理");
            System.out.println("    4.授课管理");
            System.out.println("    5.退出系统");
            System.out.println("_________________________");
            System.out.print("请选择操作：");
            try {
                int a = sc.nextInt();
                sc.nextLine();
                switch (a) {
                    case 1:
                        CourseControlMenu.ShowMenu();
                        break;
                    case 2:
                        StudentControlMenu.ShowMenu();
                        break;
                    case 3:
                        TeacherControlMenu.ShowMenu();
                        break;
                    case 4:
                        TeachControlMenu.ShowMenu();
                        break;
                    case 5:
                        System.out.println("用户成功退出！");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("输入数字不合法，请重新输入！");
                }
            } catch (InputMismatchException e) {
                System.out.println("输入格式错误，请输入数字！");
                sc.nextLine();
            }
        }
    }
}
