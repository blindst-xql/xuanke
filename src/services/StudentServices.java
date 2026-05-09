package services;

import dao.StudentDao;
import model.student;

import java.util.Scanner;

public class StudentServices {
    static Scanner sc = new Scanner(System.in);

    /**
     * 添加学生
     */
    public static void manAddStudent() {
        StudentDao dao = new StudentDao();
        student student = new student();
        System.out.println("请输入要添加的学生学号：");
        student.setStudentID(sc.nextLine());
        System.out.println("请输入要添加的学生姓名：");
        student.setStudentName(sc.nextLine());
        System.out.println("请输入要添加的学生密码：");
        student.setStudentPassword(sc.nextLine());
        System.out.println("请输入要添加的学生性别：");
        student.setStudentSex(sc.nextLine());
        System.out.println("请输入要添加的学生生日：");
        student.setStudentBirthday(sc.nextLine());
        System.out.println("请输入要添加的学生专业：");
        student.setStudentSubject(sc.nextLine());
        System.out.println("请输入要添加的学生电话：");
        student.setStudentTel(sc.nextLine());
        System.out.println("请输入要添加的学生邮箱：");
        student.setStudentEmail(sc.nextLine());
        dao.addStudent(student);
    }

    /**
     * 删除学生
     */
    public static void manDeleteStudent() {
        StudentDao dao = new StudentDao();
        System.out.println("请输入要删除的学生学号：");
        String studentID = sc.nextLine();
        dao.deleteStudent(studentID);
    }

    /**
     * 查看所有学生
     */
    public static void manListStudent() {
        StudentDao dao = new StudentDao();
        dao.selectAllStudent();
    }

    /**
     * 修改学生信息
     */
    public static void manUpdateStudent() {
        StudentDao dao = new StudentDao();
        student student = new student();
        System.out.println("请输入要修改的学生学号：");
        student.setStudentID(sc.nextLine());
        System.out.println("请输入新的学生姓名：");
        student.setStudentName(sc.nextLine());
        System.out.println("请输入新的学生密码：");
        student.setStudentPassword(sc.nextLine());
        System.out.println("请输入新的学生性别：");
        student.setStudentSex(sc.nextLine());
        System.out.println("请输入新的学生生日：");
        student.setStudentBirthday(sc.nextLine());
        System.out.println("请输入新的学生专业：");
        student.setStudentSubject(sc.nextLine());
        System.out.println("请输入新的学生电话：");
        student.setStudentTel(sc.nextLine());
        System.out.println("请输入新的学生邮箱：");
        student.setStudentEmail(sc.nextLine());
        dao.updateStudent(student);
    }
}
