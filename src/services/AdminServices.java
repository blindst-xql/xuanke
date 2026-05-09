package services;

import dao.AdminDao;
import model.admin;
import model.course;
import until.AdminMenu;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminServices {
    static Scanner sc = new Scanner(System.in);

    /**
     * 删除课程
     */
    public static void manDeleteCourse() {
        AdminDao dao = new AdminDao();
        System.out.println("请输入要删除的课程ID：");
        String courseID = sc.nextLine();
        dao.deleteCourse(courseID);
    }

    /**
     * 管理员登录
     * @param adminID 管理员账号
     * @param adminPassword 管理员密码
     */
    public void manLogin(String adminID, String adminPassword) {
        AdminDao dao = new AdminDao();
        admin admin = new admin();
        admin.setAdminID(adminID);
        admin.setAdminPassword(adminPassword);
        admin result = dao.login(admin);
        if (result != null) {
            System.out.println("登录成功！");
            AdminMenu.ShowMenu();
        } else {
            System.out.println("用户名或密码错误！");
        }
    }

    /**
     * 添加课程
     */
    public static void manAddCourse() {
        AdminDao dao = new AdminDao();
        course course = new course();
        System.out.println("请输入要添加的课程ID：");
        course.setCourseID(sc.nextLine());
        System.out.println("请输入要添加的课程名：");
        course.setCourseName(sc.nextLine());
        while (true) {
            try {
                System.out.println("请输入要添加的课程学分：");
                course.setCourseCredit(sc.nextFloat());
                sc.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("输入格式错误，请输入数字！");
                sc.nextLine();
            }
        }
        dao.addCourse(course);
    }

    /**
     * 查看所有课程
     */
    public static void manListCourse() {
        AdminDao dao = new AdminDao();
        dao.selectAllCourse();
    }

    /**
     * 修改课程
     */
    public static void manUpdateCourse() {
        AdminDao dao = new AdminDao();
        course course = new course();
        System.out.println("请输入要修改的课程ID：");
        course.setCourseID(sc.nextLine());
        System.out.println("请输入新的课程名：");
        course.setCourseName(sc.nextLine());
        while (true) {
            try {
                System.out.println("请输入新的课程学分：");
                course.setCourseCredit(sc.nextFloat());
                sc.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("输入格式错误，请输入数字！");
                sc.nextLine();
            }
        }
        dao.updateCourse(course);
    }
}
