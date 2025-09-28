<%@page import="java.util.List"%>
<%@page import="model.Food"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Food</title>
</head>
<body>
    <h2>รายการอาหารทั้งหมด</h2>

    <%
        List<Food> foods = (List<Food>) request.getAttribute("foods");
        if (foods != null && !foods.isEmpty()) {
    %>
        <table border="1" cellpadding="5" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>ชื่ออาหาร</th>
                <th>ประเภท</th>
                <th>สารอาหาร</th>
                <th>ระดับความเผ็ด</th>
                <th>ราคา</th>
            </tr>
            <%
                for (Food f : foods) {
            %>
                <tr>
                    <td><%= f.getId() %></td>
                    <td><%= f.getName() %></td>
                    <td><%= f.getType() %></td>
                    <td><%= f.getNutrientAsString() %></td>
                    <td><%= f.getHotLevel() %></td>
                    <td><%= f.getPrice() %></td>
                </tr>
            <%
                }
            %>
        </table>
    <%
        } else {
    %>
        <p>ไม่มีข้อมูลอาหารในระบบ</p>
    <%
        }
    %>
</body>
</html>
