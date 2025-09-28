package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import model.Food;

@WebServlet(name = "RetrieveAllFood", urlPatterns = {"/RetrieveAllFood"})
public class RetrieveAllFood extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // ดึงอาหารทั้งหมดจาก DB
        DBConnection dbConnection = new DBConnection();
        List<Food> foods = dbConnection.retrieveAllFood();

        // เก็บใน request attribute
        request.setAttribute("foods", foods);

        // forward ไป JSP
        request.getRequestDispatcher("/showAllFood.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}


