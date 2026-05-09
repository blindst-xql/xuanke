import model.admin;
import services.AdminServices;
import until.BaseDao;
import until.AdminMenu;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("正在连接数据库...");
        try {
            BaseDao.getCon();
            System.out.println("数据库连接成功！");
        } catch (Exception e) {
            System.out.println("数据库连接失败，请检查配置！");
            e.printStackTrace();
            return;
        }
        showLoginMenu();
    }

    /**
     * 显示登录菜单
     */
    public static void showLoginMenu() {
        Scanner sc = new Scanner(System.in);
        AdminServices adminServices = new AdminServices();
        while (true) {
            System.out.println("_________________________");
            System.out.println("      选课系统登录         ");
            System.out.println("_________________________");
            System.out.print("请输入管理员账号：");
            String adminID = sc.nextLine();
            System.out.print("请输入管理员密码：");
            String adminPassword = sc.nextLine();
            adminServices.manLogin(adminID, adminPassword);
            System.out.println("是否继续登录？(Y/N)");
            String choice = sc.nextLine();
            if (choice.equalsIgnoreCase("N")) {
                System.out.println("系统已退出！");
                System.exit(0);
            }
        }
    }
}
