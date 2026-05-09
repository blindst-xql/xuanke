package dao;

import model.student;
import until.BaseDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDao {
    /**
     * 添加学生
     * @param student 学生对象
     * @return 添加成功返回true，失败返回false
     */
    public boolean addStudent(student student) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "insert into student (studentID,studentName,studentPassword,studentSex,studentBirthday,studentSubject,studentTel,studentEmail) values(?,?,?,?,?,?,?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, student.getStudentID());
            ps.setString(2, student.getStudentName());
            ps.setString(3, student.getStudentPassword());
            ps.setString(4, student.getStudentSex());
            ps.setString(5, student.getStudentBirthday());
            ps.setString(6, student.getStudentSubject());
            ps.setString(7, student.getStudentTel());
            ps.setString(8, student.getStudentEmail());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("学生添加成功");
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 删除学生
     * @param studentID 学生ID
     * @return 删除成功返回true，失败返回false
     */
    public boolean deleteStudent(String studentID) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "delete from student where studentID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, studentID);
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("学生删除成功");
                return true;
            } else {
                System.out.println("学生删除失败，未找到该学生");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 查询所有学生
     */
    public void selectAllStudent() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from student";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            System.out.println("学号\t\t姓名\t\t性别\t\t专业\t\t电话");
            System.out.println("------------------------------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getString("studentID") + "\t\t" + rs.getString("studentName") + "\t\t" + rs.getString("studentSex") + "\t\t" + rs.getString("studentSubject") + "\t\t" + rs.getString("studentTel"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, ps, con);
        }
    }

    /**
     * 修改学生信息
     * @param student 学生对象
     * @return 修改成功返回true，失败返回false
     */
    public boolean updateStudent(student student) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "update student set studentName=?,studentPassword=?,studentSex=?,studentBirthday=?,studentSubject=?,studentTel=?,studentEmail=? where studentID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getStudentPassword());
            ps.setString(3, student.getStudentSex());
            ps.setString(4, student.getStudentBirthday());
            ps.setString(5, student.getStudentSubject());
            ps.setString(6, student.getStudentTel());
            ps.setString(7, student.getStudentEmail());
            ps.setString(8, student.getStudentID());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("学生信息修改成功");
                return true;
            } else {
                System.out.println("学生信息修改失败，未找到该学生");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 根据学生ID查询学生
     * @param studentID 学生ID
     * @return 学生对象，不存在返回null
     */
    public student getStudentById(String studentID) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from student where studentID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, studentID);
            rs = ps.executeQuery();
            if (rs.next()) {
                student student = new student();
                student.setId(rs.getInt("id"));
                student.setStudentID(rs.getString("studentID"));
                student.setStudentName(rs.getString("studentName"));
                student.setStudentPassword(rs.getString("studentPassword"));
                student.setStudentSex(rs.getString("studentSex"));
                student.setStudentBirthday(rs.getString("studentBirthday"));
                student.setStudentSubject(rs.getString("studentSubject"));
                student.setStudentTel(rs.getString("studentTel"));
                student.setStudentEmail(rs.getString("studentEmail"));
                return student;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, ps, con);
        }
        return null;
    }

    /**
     * 关闭数据库资源
     * @param rs ResultSet对象
     * @param ps PreparedStatement对象
     * @param con Connection对象
     */
    private void closeResources(ResultSet rs, PreparedStatement ps, Connection con) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
