package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.Food;

@WebServlet(name = "AddNewFoodServlet", urlPatterns = {"/AddNewFoodServlet"})
public class AddNewFoodServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // รับค่าจาก form
        String foodName = request.getParameter("foodName");
        String foodType = request.getParameter("foodType");
        String[] nutrient = request.getParameterValues("nutrient"); // เลือกหลายค่า
        String hotLevel = request.getParameter("hotLevel");
        int price = 0;

        try {
            price = Integer.parseInt(request.getParameter("foodPrice"));
        } catch (NumberFormatException e) {
            System.out.println(">>> Price parse error: " + e.getMessage());
        }

        // สร้าง Food object
        Food food = new Food();
        food.setName(foodName);
        food.setType(foodType);
        food.setNutrient(nutrient);
        food.setHotLevel(hotLevel);
        food.setPrice(price);

        // บันทึกลง DB
        DBConnection dbConnection = new DBConnection();
        boolean success = dbConnection.insertNewFood(food);
        if (!success) {
            System.out.println(">>> AddNewFoodServlet ERROR");
        }

        // เก็บ Food ไว้ใน session
        HttpSession session = request.getSession();
        session.setAttribute("food", food);

        // forward ไปหน้า success
        request.getRequestDispatcher("/addNewFoodSuccess.jsp").forward(request, response);
    }
}
