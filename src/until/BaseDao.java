package until;

import java.sql.Connection;
import java.sql.DriverManager;

public class BaseDao {
    private static String driver="com.mysql.cj.jdbc.Driver";
    private static String url="jdbc:mysql://localhost:3306/java_sscs?&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static String user="root";
    private static String password="root";
    public static Connection getCon () throws Exception{
        Class.forName(driver);
        //System.out.println("加载");
        Connection con = DriverManager.getConnection(url, user, password);
        //System.out.println("连接");
        return con;
    }
    public static void main(String[] args) {
        try {
            BaseDao.getCon();
            System.out.println("成功");
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

}
