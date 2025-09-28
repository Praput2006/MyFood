package controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Food;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/srikai?useSSL=false&serverTimezone=Asia/Bangkok";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // ปรับตาม DB จริง

    // สร้าง connection
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Insert Food ใหม่
    public boolean insertNewFood(Food food) {
        boolean result = false;
        String sql = "INSERT INTO food (name, type, nutrient, hotLevel, price) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // แปลง nutrient array เป็น string
            String nutrientStr = (food.getNutrient() != null) ? String.join(";", food.getNutrient()) : "";

            // LOG ตรวจสอบค่า
            System.out.println("Inserting food: " + food.getName());
            System.out.println("Type: " + food.getType());
            System.out.println("Nutrients: " + nutrientStr);
            System.out.println("HotLevel: " + food.getHotLevel());
            System.out.println("Price: " + food.getPrice());

            ps.setString(1, food.getName());
            ps.setString(2, food.getType());
            ps.setString(3, nutrientStr);
            ps.setString(4, food.getHotLevel());
            ps.setInt(5, food.getPrice());

            int rows = ps.executeUpdate();
            result = rows > 0;
            if(result) System.out.println("Insert successful!");
            else System.out.println("Insert failed!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    // ดึงอาหารทั้งหมด
    public List<Food> retrieveAllFood() {
        List<Food> foodList = new ArrayList<>();
        String sql = "SELECT * FROM food";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Food food = new Food();
                food.setId(rs.getString("id"));
                food.setName(rs.getString("name"));
                food.setType(rs.getString("type"));
                food.setHotLevel(rs.getString("hotLevel"));
                food.setPrice(rs.getInt("price"));
                String nutrientStr = rs.getString("nutrient");
                food.setNutrientFromString(nutrientStr);
                foodList.add(food);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return foodList;
    }
}
