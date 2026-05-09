package until;

import java.util.InputMismatchException;
import java.util.Scanner;
import services.TeacherServices;

public class TeacherControlMenu {
    /**
     * 显示教师管理菜单
     */
    public static void ShowMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("_________________________");
            System.out.println("      教师管理菜单         ");
            System.out.println("    1.教师新增");
            System.out.println("    2.教师查看");
            System.out.println("    3.教师删除");
            System.out.println("    4.教师修改");
            System.out.println("    5.返回上级菜单");
            System.out.println("_________________________");
            System.out.print("请选择操作：");
            try {
                int a = sc.nextInt();
                sc.nextLine();
                switch (a) {
                    case 1:
                        TeacherServices.manAddTeacher();
                        break;
                    case 2:
                        TeacherServices.manListTeacher();
                        break;
                    case 3:
                        TeacherServices.manDeleteTeacher();
                        break;
                    case 4:
                        TeacherServices.manUpdateTeacher();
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
