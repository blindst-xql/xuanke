package until;

import java.util.InputMismatchException;
import java.util.Scanner;
import services.TeachServices;

public class TeachControlMenu {
    /**
     * 显示授课管理菜单
     */
    public static void ShowMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("_________________________");
            System.out.println("      授课管理菜单         ");
            System.out.println("    1.授课新增");
            System.out.println("    2.授课查看");
            System.out.println("    3.授课删除");
            System.out.println("    4.授课修改");
            System.out.println("    5.返回上级菜单");
            System.out.println("_________________________");
            System.out.print("请选择操作：");
            try {
                int a = sc.nextInt();
                sc.nextLine();
                switch (a) {
                    case 1:
                        TeachServices.manAddTeach();
                        break;
                    case 2:
                        TeachServices.manListTeach();
                        break;
                    case 3:
                        TeachServices.manDeleteTeach();
                        break;
                    case 4:
                        TeachServices.manUpdateTeach();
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
