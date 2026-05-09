package services;

import dao.TeachDao;
import model.teach;

import java.util.Scanner;

public class TeachServices {
    static Scanner sc = new Scanner(System.in);

    /**
     * 添加授课记录
     */
    public static void manAddTeach() {
        TeachDao dao = new TeachDao();
        teach teach = new teach();
        System.out.println("请输入教师ID：");
        teach.setTeacherID(sc.nextLine());
        System.out.println("请输入课程ID：");
        teach.setCourseID(sc.nextLine());
        System.out.println("请输入授课日期：");
        teach.setTeachDate(sc.nextLine());
        dao.addTeach(teach);
    }

    /**
     * 删除授课记录
     */
    public static void manDeleteTeach() {
        TeachDao dao = new TeachDao();
        System.out.println("请输入要删除授课记录的教师ID：");
        String teacherID = sc.nextLine();
        System.out.println("请输入要删除授课记录的课程ID：");
        String courseID = sc.nextLine();
        dao.deleteTeach(teacherID, courseID);
    }

    /**
     * 查看所有授课记录
     */
    public static void manListTeach() {
        TeachDao dao = new TeachDao();
        dao.selectAllTeach();
    }

    /**
     * 修改授课记录
     */
    public static void manUpdateTeach() {
        TeachDao dao = new TeachDao();
        teach teach = new teach();
        System.out.println("请输入要修改授课记录的教师ID：");
        teach.setTeacherID(sc.nextLine());
        System.out.println("请输入要修改授课记录的课程ID：");
        teach.setCourseID(sc.nextLine());
        System.out.println("请输入新的授课日期：");
        teach.setTeachDate(sc.nextLine());
        dao.updateTeach(teach);
    }
}
