package services;

import dao.TeacherDao;
import model.teacher;

import java.util.Scanner;

public class TeacherServices {
    static Scanner sc = new Scanner(System.in);

    /**
     * 添加教师
     */
    public static void manAddTeacher() {
        TeacherDao dao = new TeacherDao();
        teacher teacher = new teacher();
        System.out.println("请输入要添加的教师ID：");
        teacher.setTeacherID(sc.nextLine());
        System.out.println("请输入要添加的教师姓名：");
        teacher.setTeacherName(sc.nextLine());
        System.out.println("请输入要添加的教师密码：");
        teacher.setTeacherPassword(sc.nextLine());
        System.out.println("请输入要添加的教师性别：");
        teacher.setTeacherSex(sc.nextLine());
        System.out.println("请输入要添加的教师生日：");
        teacher.setTeacherBirthday(sc.nextLine());
        System.out.println("请输入要添加的教师职称：");
        teacher.setTeacherTitle(sc.nextLine());
        System.out.println("请输入要添加的教师电话：");
        teacher.setTeacherTel(sc.nextLine());
        System.out.println("请输入要添加的教师邮箱：");
        teacher.setTeacherEmail(sc.nextLine());
        dao.addTeacher(teacher);
    }

    /**
     * 删除教师
     */
    public static void manDeleteTeacher() {
        TeacherDao dao = new TeacherDao();
        System.out.println("请输入要删除的教师ID：");
        String teacherID = sc.nextLine();
        dao.deleteTeacher(teacherID);
    }

    /**
     * 查看所有教师
     */
    public static void manListTeacher() {
        TeacherDao dao = new TeacherDao();
        dao.selectAllTeacher();
    }

    /**
     * 修改教师信息
     */
    public static void manUpdateTeacher() {
        TeacherDao dao = new TeacherDao();
        teacher teacher = new teacher();
        System.out.println("请输入要修改的教师ID：");
        teacher.setTeacherID(sc.nextLine());
        System.out.println("请输入新的教师姓名：");
        teacher.setTeacherName(sc.nextLine());
        System.out.println("请输入新的教师密码：");
        teacher.setTeacherPassword(sc.nextLine());
        System.out.println("请输入新的教师性别：");
        teacher.setTeacherSex(sc.nextLine());
        System.out.println("请输入新的教师生日：");
        teacher.setTeacherBirthday(sc.nextLine());
        System.out.println("请输入新的教师职称：");
        teacher.setTeacherTitle(sc.nextLine());
        System.out.println("请输入新的教师电话：");
        teacher.setTeacherTel(sc.nextLine());
        System.out.println("请输入新的教师邮箱：");
        teacher.setTeacherEmail(sc.nextLine());
        dao.updateTeacher(teacher);
    }
}
