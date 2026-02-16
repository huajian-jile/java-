package 第九章数据库操作;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
//准备工作：
//安装好 MySQL 数据库。
//在数据库中创建一个表，比如叫 users。
//在项目中导入 mysql-connector-java 依赖（jar包）。

// 用户实体类
class User {
    private int id;
    private String name;
    private String email;

    // 构造方法
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // 为了方便打印，重写 toString
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }

    // getter 和 setter 省略了，实际开发中需要写全
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

public class JdbcExample {

    // 数据库连接配置 (注意：这里的时区 serverTimezone 可能需要根据你的设置调整)
    private static final String URL = "jdbc:mysql://localhost:3306/testdb?serverTimezone=UTC&useSSL=false";
    private static final String USERNAME = "root"; // 改成你的用户名
    private static final String PASSWORD = "123456"; // 改成你的密码

    public static void main(String[] args) {
        JdbcExample example = new JdbcExample();

        // 1. 查询所有数据
        System.out.println("=== 查询所有用户 ===");
        List<User> users = example.findAllUsers();
        users.forEach(System.out::println);

        // 2. 插入一条数据
        System.out.println("\n=== 插入新用户 ===");
        User newUser = new User("李四", "lisi@example.com");
        example.insertUser(newUser);
        System.out.println("插入成功");

        // 3. 更新数据
        System.out.println("\n=== 更新用户（假设更新刚才插入的用户） ===");
        // 这里简单起见，假设 id=2 的用户改为“李四-修改”
        example.updateUser(2, "李四-修改", "newemail@example.com");

        // 4. 再次查询看是否更新
        System.out.println("\n=== 最终数据 ===");
        example.findAllUsers().forEach(System.out::println);

        // 5. 删除数据 (演示用，可以注释掉)
        // example.deleteUser(2);
    }

    // 1. 查询：获取所有用户
    public List<User> findAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User(rs.getString("name"), rs.getString("email"));
                user.setId(rs.getInt("id"));
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    // 2. 插入：添加新用户
    public void insertUser(User user) {
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             // 使用 PreparedStatement 防止 SQL 注入
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.executeUpdate(); // 执行更新（增删改都用这个）

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. 更新：修改用户信息
    public void updateUser(int id, String newName, String newEmail) {
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newName);
            pstmt.setString(2, newEmail);
            pstmt.setInt(3, id);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("受影响的行数: " + rowsAffected);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. 删除：删除用户
    public void deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("删除成功");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}