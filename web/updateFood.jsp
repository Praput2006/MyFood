<%-- 
    Document   : updateFood
    Created on : Jul 18, 2024, 12:04:00 PM
    Author     : ASUS
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Food" %>
<!DOCTYPE html>
<html>
    <body>
        <% Food food = (Food) session.getAttribute("food");%>
        <p>แก้ไขข้อมูลอาหาร</p>
        <form action="AddNewFoodServlet">
            Name: <input type="text" name="foodName" required><br>

        Category:
        <select name="foodType">
            <option value="boiled">Boiled</option>
            <option value="stir-fried">Stir-fried</option>
            <option value="curry">Curry</option>
            <option value="fried">Fried</option>
            <option value="salad">Salad</option>
        </select><br><br>

        Nutrients:<br>
        <input type="checkbox" name="nutrient" value="Protein"> Protein
        <input type="checkbox" name="nutrient" value="Fat"> Fat<br>
        <input type="checkbox" name="nutrient" value="Vitamin"> Vitamin
        <input type="checkbox" name="nutrient" value="Carbohydrate"> Carbohydrate<br><br>

        Spiciness:<br>
        <input type="radio" name="hotLevel" value="Not spicy" required> Not spicy
        <input type="radio" name="hotLevel" value="Mild"> Mild
        <input type="radio" name="hotLevel" value="Very spicy"> Very spicy<br><br>

        Price: <input type="number" name="foodPrice" required><br><br>
            <input type="submit" value="แก้ไข">            
        </form>
        <% session.removeAttribute("food"); %>
    </body>
</html>
