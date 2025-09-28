
import controller.DBConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Food;



/**
 *
 * @author asus
 */
@WebServlet("/AddNewFoodMySQL")


public class AddNewFoodMySQL extends HttpServlet {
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

    String foodName = request.getParameter("foodName"); 
    String foodType = request.getParameter("foodType"); 
    String[] nutrient = request.getParameterValues("nutrient");
    String hotLevel = request.getParameter("hotLevel");
    int price = 0;

    try {
        price = Integer.parseInt(request.getParameter("foodPrice"));
    } catch (NumberFormatException e) {
        System.out.println("Price parse error: " + e.getMessage());
    }

    Food food = new Food();
    food.setName(foodName);
    food.setType(foodType);
    food.setNutrient(nutrient);
    food.setHotLevel(hotLevel);
    food.setPrice(price);

    DBConnection dbConnection = new DBConnection();
    boolean success = dbConnection.insertNewFood(food);
    if (!success) {
        System.out.println(">>> AddNewFoodMySQL ERROR");
    }

    request.getSession().setAttribute("food", food);
    request.getRequestDispatcher("/addNewFoodSuccess.jsp").forward(request, response);
}

        
    
    }


    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
 