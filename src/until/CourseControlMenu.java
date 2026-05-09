package until;

import java.util.InputMismatchException;
import java.util.Scanner;
import services.AdminServices;

public class CourseControlMenu {
    /**
     * 显示课程管理菜单
     */
    public static void ShowMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("_________________________");
            System.out.println("      课程管理菜单         ");
            System.out.println("    1.课程新增");
            System.out.println("    2.课程查看");
            System.out.println("    3.课程删除");
            System.out.println("    4.课程修改");
            System.out.println("    5.返回上级菜单");
            System.out.println("_________________________");
            System.out.print("请选择操作：");
            try {
                int a = sc.nextInt();
                sc.nextLine();
                switch (a) {
                    case 1:
                        AdminServices.manAddCourse();
                        break;
                    case 2:
                        AdminServices.manListCourse();
                        break;
                    case 3:
                        AdminServices.manDeleteCourse();
                        break;
                    case 4:
                        AdminServices.manUpdateCourse();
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
