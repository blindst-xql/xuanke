package until;

import java.util.InputMismatchException;
import java.util.Scanner;
import services.StudentServices;

public class StudentControlMenu {
    /**
     * 显示学生管理菜单
     */
    public static void ShowMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("_________________________");
            System.out.println("      学生管理菜单         ");
            System.out.println("    1.学生新增");
            System.out.println("    2.学生查看");
            System.out.println("    3.学生删除");
            System.out.println("    4.学生修改");
            System.out.println("    5.返回上级菜单");
            System.out.println("_________________________");
            System.out.print("请选择操作：");
            try {
                int a = sc.nextInt();
                sc.nextLine();
                switch (a) {
                    case 1:
                        StudentServices.manAddStudent();
                        break;
                    case 2:
                        StudentServices.manListStudent();
                        break;
                    case 3:
                        StudentServices.manDeleteStudent();
                        break;
                    case 4:
                        StudentServices.manUpdateStudent();
                        break;
                    case 5:
                        return;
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
