package dao;

import model.admin;
import model.course;
import until.BaseDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDao {
    /**
     * 管理员登录验证
     * @param admin 管理员对象
     * @return 登录成功返回管理员对象，失败返回null
     */
    public admin login(admin admin) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from admin where adminID=? and adminPassword=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, admin.getAdminID());
            ps.setString(2, admin.getAdminPassword());
            rs = ps.executeQuery();
            admin admins = null;
            if (rs.next()) {
                admins = new admin();
                admins.setAdminID(rs.getString("adminID"));
                admins.setAdminPassword(rs.getString("adminPassword"));
                return admins;
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, ps, con);
        }
        return null;
    }

    /**
     * 添加课程
     * @param course 课程对象
     * @return 添加成功返回true，失败返回false
     */
    public boolean addCourse(course course) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "insert into course (courseID,courseName,courseCredit) values(?,?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, course.getCourseID());
            ps.setString(2, course.getCourseName());
            ps.setFloat(3, course.getCourseCredit());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("课程添加成功");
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
     * 删除课程
     * @param courseID 课程ID
     * @return 删除成功返回true，失败返回false
     */
    public boolean deleteCourse(String courseID) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "delete from course where courseID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, courseID);
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("课程删除成功");
                return true;
            } else {
                System.out.println("课程删除失败，未找到该课程");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 查询所有课程
     */
    public void selectAllCourse() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from course";
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            System.out.println("课程ID\t\t课程名\t\t学分");
            System.out.println("----------------------------------------");
            while (rs.next()) {
                System.out.println(rs.getString("courseID") + "\t\t" + rs.getString("courseName") + "\t\t" + rs.getFloat("courseCredit"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(rs, ps, con);
        }
    }

    /**
     * 修改课程
     * @param course 课程对象
     * @return 修改成功返回true，失败返回false
     */
    public boolean updateCourse(course course) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = BaseDao.getCon();
            String sql = "update course set courseName=?,courseCredit=? where courseID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, course.getCourseName());
            ps.setFloat(2, course.getCourseCredit());
            ps.setString(3, course.getCourseID());
            int a = ps.executeUpdate();
            if (a > 0) {
                System.out.println("课程修改成功");
                return true;
            } else {
                System.out.println("课程修改失败，未找到该课程");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources(null, ps, con);
        }
        return false;
    }

    /**
     * 根据课程ID查询课程
     * @param courseID 课程ID
     * @return 课程对象，不存在返回null
     */
    public course getCourseById(String courseID) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = BaseDao.getCon();
            String sql = "select * from course where courseID=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, courseID);
            rs = ps.executeQuery();
            if (rs.next()) {
                course course = new course();
                course.setCourseID(rs.getString("courseID"));
                course.setCourseName(rs.getString("courseName"));
                course.setCourseCredit(rs.getFloat("courseCredit"));
                return course;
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
