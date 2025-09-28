<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Food, java.util.Arrays" %>
<!DOCTYPE html>

        <!-- get session object movie -->
        <% Food food = (Food) session.getAttribute("food");%>
        <p>อาหารที่เพิ่มได้แล้ว</p>
        id: <%=food.getId() %><br/>
        Name: <%= food.getName() %><br/>
        Category: <%= food.getType() %><br/>
        Nutrients: <%= Arrays.toString(food.getNutrient()) %><br/>
        Spiciness: <%= food.getHotLevel() %><br/>
        Price: <%=food.getPrice() %><br/>
        <a href="updateFood.jsp">แก้ไขข้อมูลอาหาร</a><br/>
        <a href="addNewFood.html">เพิ่มอาหาร</a>
        

